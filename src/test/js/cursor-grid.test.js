const assert = require('node:assert/strict');
const test = require('node:test');

const { mount } = require('../../main/resources/static/js/cursor-grid.js');

function createHarness(options = {}) {
  let now = 0;
  let nextFrame = 1;
  const frames = new Map();
  const handlers = {};
  const fills = [];
  const transforms = [];
  let resizeCallback;
  const context = {
    globalAlpha: 1,
    fillStyle: '',
    clearRect() {},
    fillRect(x, y, width, height) {
      fills.push({ x, y, width, height, alpha: this.globalAlpha });
    },
    setTransform(...args) { transforms.push(args); },
  };
  const canvas = {
    width: 0,
    height: 0,
    style: {},
    getContext() { return context; },
  };
  const section = {
    querySelector(selector) {
      return selector === '[data-cursor-grid-canvas]' ? canvas : null;
    },
    getBoundingClientRect() { return { left: 10, top: 20, width: 400, height: 240 }; },
    addEventListener(name, callback) { handlers[name] = callback; },
    removeEventListener(name) { delete handlers[name]; },
  };
  const window = {
    devicePixelRatio: 2,
    matchMedia(query) {
      return { matches: query === '(prefers-reduced-motion: reduce)' ? !!options.reducedMotion : !!options.coarsePointer };
    },
    requestAnimationFrame(callback) {
      const id = nextFrame++;
      frames.set(id, callback);
      return id;
    },
    cancelAnimationFrame(id) { frames.delete(id); },
    ResizeObserver: class {
      constructor(callback) { resizeCallback = callback; }
      observe() {}
      disconnect() {}
    },
    addEventListener() {},
    removeEventListener() {},
    performance: { now: () => now },
  };
  const document = {
    documentElement: { classList: { contains: () => true } },
  };
  const environment = { window, document };

  return {
    canvas,
    context,
    environment,
    fills,
    frames,
    handlers,
    section,
    transforms,
    setNow(value) { now = value; },
    runFrame(timestamp) {
      const pending = Array.from(frames.entries());
      frames.clear();
      pending.forEach(([, callback]) => callback(timestamp));
    },
    triggerResize() { resizeCallback(); },
  };
}

test('pointer movement interpolates square cells and lets the trail fade out', () => {
  const harness = createHarness();
  const cleanup = mount(harness.section, harness.environment);
  assert.equal(typeof cleanup, 'function');

  harness.handlers.pointermove({ clientX: 70, clientY: 80, pointerType: 'mouse' });
  harness.runFrame(16);
  assert.ok(harness.fills.length > 0, 'pointer movement should draw individual squares');
  assert.ok(harness.fills.every((cell) => cell.width === cell.height), 'trail cells should be square');

  harness.fills.length = 0;
  harness.setNow(20);
  harness.handlers.pointermove({ clientX: 210, clientY: 80, pointerType: 'mouse' });
  harness.runFrame(36);
  assert.ok(harness.fills.some((cell) => cell.x >= 100 && cell.x <= 180), 'interpolation should illuminate the path between pointer positions');

  harness.fills.length = 0;
  harness.runFrame(900);
  assert.equal(harness.fills.length, 0, 'expired cells should no longer be drawn');
  assert.equal(harness.frames.size, 0, 'animation should stop after the trail fades');
  cleanup();
});

test('canvas scales for high-DPI displays and resizes with its hero', () => {
  const harness = createHarness();
  const cleanup = mount(harness.section, harness.environment);
  assert.equal(harness.canvas.width, 800);
  assert.equal(harness.canvas.height, 480);
  assert.deepEqual(harness.transforms[0], [2, 0, 0, 2, 0, 0]);

  harness.section.getBoundingClientRect = () => ({ left: 10, top: 20, width: 600, height: 300 });
  harness.triggerResize();
  assert.equal(harness.canvas.width, 1200);
  assert.equal(harness.canvas.height, 600);
  cleanup();
});

test('reduced motion and coarse pointers disable the animated trail', () => {
  for (const options of [{ reducedMotion: true }, { coarsePointer: true }]) {
    const harness = createHarness(options);
    assert.equal(mount(harness.section, harness.environment), null);
    assert.deepEqual(harness.handlers, {});
    assert.equal(harness.frames.size, 0);
  }
});