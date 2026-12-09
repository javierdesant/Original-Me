// Progressive enhancement only: every page works without this script.
(function () {
  var root = document.documentElement;
  var loader = document.querySelector('[data-page-loader]');

  function hideLoader() {
    if (!loader) return;
    loader.classList.add('is-hidden');
  }

  function showLoader() {
    if (!loader) return;
    loader.classList.remove('is-hidden');
  }

  hideLoader();
  window.addEventListener('pageshow', hideLoader);
  document.addEventListener('click', function (event) {
    var link = event.target.closest('a');
    if (!link || event.defaultPrevented || event.button !== 0) return;
    if (link.target === '_blank' || link.hasAttribute('download')) return;
    if (link.origin !== window.location.origin || link.pathname === window.location.pathname && link.hash) return;
    showLoader();
  });

  document.querySelectorAll('[data-theme-toggle]').forEach(function (btn) {
    btn.addEventListener('click', function () {
      var dark = root.classList.toggle('dark');
      try { localStorage.setItem('theme', dark ? 'dark' : 'light'); } catch (e) {}
    });
  });

  document.querySelectorAll('[data-print]').forEach(function (btn) {
    btn.addEventListener('click', function () { window.print(); });
  });

  var sectionLinks = document.querySelectorAll('[data-nav-section]');
  var sections = Array.prototype.map.call(sectionLinks, function (link) {
    return {
      link: link,
      section: document.getElementById(link.getAttribute('data-nav-section'))
    };
  }).filter(function (entry) { return entry.section; });

  if (sections.length && 'IntersectionObserver' in window) {
    var activeSection = null;
    var observer = new IntersectionObserver(function (entries) {
      entries.forEach(function (entry) {
        if (entry.isIntersecting) activeSection = entry.target;
      });
      if (!activeSection) return;
      sections.forEach(function (entry) {
        var active = entry.section === activeSection;
        entry.link.classList.toggle('!text-oxford-900', active);
        entry.link.classList.toggle('underline', active);
        entry.link.classList.toggle('decoration-spring', active);
        entry.link.classList.toggle('decoration-2', active);
        entry.link.classList.toggle('underline-offset-8', active);
        entry.link.classList.toggle('dark:!text-paper', active);
        if (active) entry.link.setAttribute('aria-current', 'location');
        else entry.link.removeAttribute('aria-current');
      });
    }, { rootMargin: '-20% 0px -65% 0px', threshold: 0 });
    sections.forEach(function (entry) { observer.observe(entry.section); });
  }

  var group = document.querySelector('[data-filter-group]');
  if (group) {
    var buttons = group.querySelectorAll('[data-filter]');
    var sections = document.querySelectorAll('[data-filter-section]');
    buttons.forEach(function (btn) {
      btn.addEventListener('click', function () {
        var key = btn.getAttribute('data-filter');
        buttons.forEach(function (b) { b.setAttribute('aria-pressed', String(b === btn)); });
        sections.forEach(function (s) {
          s.hidden = key !== 'all' && s.getAttribute('data-filter-section') !== key;
        });
      });
    });
  }
})();
