(function () {
  var header = document.querySelector('.site-header');
  var isHome = document.body.getAttribute('data-home') === 'true';

  // ---- header background: transparent on top of home hero, solid elsewhere ----
  function onScroll() {
    if (!header) return;
    if (!isHome) { header.classList.add('solid'); return; }
    if (window.scrollY > 40) header.classList.add('solid');
    else header.classList.remove('solid');
  }
  window.addEventListener('scroll', onScroll, { passive: true });
  onScroll();

  // ---- mobile hamburger ----
  var burger = header && header.querySelector('.hamburger');
  if (burger) {
    burger.addEventListener('click', function () {
      header.classList.toggle('nav-open');
    });
  }

  // ---- reveal-on-scroll ----
  function revealInit() {
    var els = document.querySelectorAll('.reveal:not(.in)');
    if (!('IntersectionObserver' in window)) {
      els.forEach(function (e) { e.classList.add('in'); });
      return;
    }
    var io = new IntersectionObserver(function (entries) {
      entries.forEach(function (en) {
        if (en.isIntersecting) { en.target.classList.add('in'); io.unobserve(en.target); }
      });
    }, { threshold: .12, rootMargin: '0px 0px -8% 0px' });
    els.forEach(function (e) { io.observe(e); });
  }
  revealInit();
})();
