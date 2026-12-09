(function (root, factory) {
  var api = factory();
  if (typeof module === 'object' && module.exports) module.exports = api;
  if (root) root.JdsCursorGrid = api;
})(typeof window !== 'undefined' ? window : null, function () {
  var CELL_SPACING = 28;
  var CELL_SIZE = 12;
  var INTERACTION_RADIUS = 3.4;
  var FADE_DURATION = 760;

  function mount(section, environment) {
    var window = environment && environment.window || (typeof globalThis !== 'undefined' ? globalThis : null);
    var document = environment && environment.document || (window && window.document);
    if (!window || !document || !section) return null;

    var media = typeof window.matchMedia === 'function' ? window.matchMedia.bind(window) : function () { return { matches: false }; };
    if (media('(prefers-reduced-motion: reduce)').matches || media('(pointer: coarse)').matches) return null;

    var canvas = section.querySelector('[data-cursor-grid-canvas]');
    var context = canvas && canvas.getContext('2d');
    if (!context) return null;

    var activeCells = new Map();
    var previousPointer = null;
    var animationFrame = null;
    var observer = null;
    var disposed = false;

    function resize() {
      var bounds = section.getBoundingClientRect();
      var width = Math.max(0, bounds.width);
      var height = Math.max(0, bounds.height);
      var ratio = Math.min(window.devicePixelRatio || 1, 2.5);
      canvas.width = Math.round(width * ratio);
      canvas.height = Math.round(height * ratio);
      canvas.style.width = width + 'px';
      canvas.style.height = height + 'px';
      context.setTransform(ratio, 0, 0, ratio, 0, 0);
      if (width === 0 || height === 0) activeCells.clear();
    }

    function activateAt(x, y, activatedAt) {
      var centerColumn = Math.round(x / CELL_SPACING);
      var centerRow = Math.round(y / CELL_SPACING);
      var radiusSquared = INTERACTION_RADIUS * INTERACTION_RADIUS;

      for (var row = centerRow - 3; row <= centerRow + 3; row += 1) {
        for (var column = centerColumn - 3; column <= centerColumn + 3; column += 1) {
          var distanceX = column - centerColumn;
          var distanceY = row - centerRow;
          var distanceSquared = distanceX * distanceX + distanceY * distanceY;
          if (distanceSquared > radiusSquared) continue;

          var distance = Math.sqrt(distanceSquared);
          var intensity = 0.36 + 0.64 * (1 - distance / INTERACTION_RADIUS);
          var key = column + ':' + row;
          var existing = activeCells.get(key);
          activeCells.set(key, {
            column: column,
            row: row,
            intensity: existing ? Math.max(existing.intensity, intensity) : intensity,
            activatedAt: activatedAt,
          });
        }
      }
    }

    function pointerMove(event) {
      if (event.pointerType && event.pointerType !== 'mouse' && event.pointerType !== 'pen') return;
      var bounds = section.getBoundingClientRect();
      var point = { x: event.clientX - bounds.left, y: event.clientY - bounds.top };
      if (point.x < 0 || point.y < 0 || point.x > bounds.width || point.y > bounds.height) return;

      var now = window.performance && typeof window.performance.now === 'function' ? window.performance.now() : Date.now();
      if (previousPointer) {
        var dx = point.x - previousPointer.x;
        var dy = point.y - previousPointer.y;
        var distance = Math.sqrt(dx * dx + dy * dy);
        var steps = Math.max(1, Math.ceil(distance / (CELL_SPACING * 0.45)));
        for (var step = 0; step <= steps; step += 1) {
          var progress = step / steps;
          activateAt(previousPointer.x + dx * progress, previousPointer.y + dy * progress, now);
        }
      } else {
        activateAt(point.x, point.y, now);
      }

      previousPointer = point;
      scheduleFrame();
    }

    function scheduleFrame() {
      if (disposed || animationFrame !== null || activeCells.size === 0) return;
      animationFrame = window.requestAnimationFrame(draw);
    }

    function draw(timestamp) {
      animationFrame = null;
      if (disposed) return;

      var bounds = section.getBoundingClientRect();
      context.clearRect(0, 0, bounds.width, bounds.height);
      var isDark = document.documentElement.classList.contains('dark');
      context.fillStyle = isDark ? '#6db33f' : '#4a7d2a';
      var remaining = 0;

      activeCells.forEach(function (cell, key) {
        var age = Math.max(0, timestamp - cell.activatedAt);
        var progress = Math.max(0, 1 - age / FADE_DURATION);
        if (progress === 0) {
          activeCells.delete(key);
          return;
        }

        var variation = ((cell.column * 17 + cell.row * 31) % 5) * 0.025;
        context.globalAlpha = Math.pow(progress, 2) * (0.33 + cell.intensity * 0.27 + variation);
        var offset = (CELL_SPACING - CELL_SIZE) / 2;
        context.fillRect(cell.column * CELL_SPACING + offset, cell.row * CELL_SPACING + offset, CELL_SIZE, CELL_SIZE);
        remaining += 1;
      });

      context.globalAlpha = 1;
      if (remaining > 0) scheduleFrame();
    }

    function pointerLeave() {
      previousPointer = null;
    }

    resize();
    section.addEventListener('pointermove', pointerMove, { passive: true });
    section.addEventListener('pointerleave', pointerLeave, { passive: true });
    if (typeof window.ResizeObserver === 'function') {
      observer = new window.ResizeObserver(resize);
      observer.observe(section);
    } else {
      window.addEventListener('resize', resize, { passive: true });
    }

    return function cleanup() {
      disposed = true;
      section.removeEventListener('pointermove', pointerMove);
      section.removeEventListener('pointerleave', pointerLeave);
      if (observer) observer.disconnect();
      else window.removeEventListener('resize', resize);
      if (animationFrame !== null) window.cancelAnimationFrame(animationFrame);
      activeCells.clear();
      context.clearRect(0, 0, canvas.width, canvas.height);
    };
  }

  return { mount: mount };
});