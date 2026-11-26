document.addEventListener('DOMContentLoaded', () => {
  /* =========================================================
     1. DARK / LIGHT THEME TOGGLE
  ========================================================= */
  const themeToggle = document.getElementById('theme-toggle');
  const themeIcon = document.getElementById('theme-icon');
  const savedTheme = localStorage.getItem('zs-theme');

  if (savedTheme === 'light') {
    document.body.classList.add('light-mode');
    themeIcon.classList.replace('fa-sun', 'fa-moon');
  }

  themeToggle.addEventListener('click', () => {
    document.body.classList.toggle('light-mode');
    const isLight = document.body.classList.contains('light-mode');
    themeIcon.classList.toggle('fa-sun', !isLight);
    themeIcon.classList.toggle('fa-moon', isLight);
    localStorage.setItem('zs-theme', isLight ? 'light' : 'dark');
  });

  /* =========================================================
     2. MOBILE NAVIGATION MENU
  ========================================================= */
  const mobileToggle = document.getElementById('mobile-toggle');
  const mobileIcon = document.getElementById('mobile-icon');
  const navLinksContainer = document.getElementById('nav-links');
  const navLinks = document.querySelectorAll('.nav-link');

  mobileToggle.addEventListener('click', () => {
    const isOpen = navLinksContainer.classList.toggle('open');
    mobileIcon.classList.toggle('fa-bars', !isOpen);
    mobileIcon.classList.toggle('fa-xmark', isOpen);
  });

  navLinks.forEach((link) => {
    link.addEventListener('click', () => {
      navLinksContainer.classList.remove('open');
      mobileIcon.classList.replace('fa-xmark', 'fa-bars');
    });
  });

  /* =========================================================
     3. HERO TYPING / ROTATING TEXT EFFECT
  ========================================================= */
  const roles = [
    'Web Developer',
    'CCN University Student',
    'C & Python Programmer',
    '5th Semester Student'
  ];
  const typingElement = document.getElementById('typing-text');
  let roleIndex = 0;
  let charIndex = 0;
  let isDeleting = false;

  function typeEffect() {
    const currentRole = roles[roleIndex];

    if (isDeleting) {
      typingElement.textContent = currentRole.substring(0, charIndex - 1);
      charIndex--;
    } else {
      typingElement.textContent = currentRole.substring(0, charIndex + 1);
      charIndex++;
    }

    let speed = isDeleting ? 50 : 95;

    if (!isDeleting && charIndex === currentRole.length) {
      speed = 1500;
      isDeleting = true;
    } else if (isDeleting && charIndex === 0) {
      isDeleting = false;
      roleIndex = (roleIndex + 1) % roles.length;
      speed = 350;
    }

    setTimeout(typeEffect, speed);
  }

  typeEffect();

  /* =========================================================
     4. INTERACTIVE WELCOME GREETING (BANNER + TOAST)
  ========================================================= */
  const sayHelloBtn = document.getElementById('say-hello-btn');
  const welcomeBanner = document.getElementById('welcome-banner');
  const welcomeBannerText = document.getElementById('welcome-banner-text');
  const toast = document.getElementById('greeting-toast');
  const toastMessage = document.getElementById('toast-message');
  let toastTimer;

  const greetings = [
    'Assalamu Alaikum & Welcome! Thanks for visiting Zeshan Sarker’s portfolio.',
    'Hello there! Great to see you exploring my web development & academic projects.',
    'Welcome! Feel free to check out my projects or reach out via email or phone.'
  ];
  let greetingIndex = 0;

  function showWelcomeGreeting() {
    const hour = new Date().getHours();
    const timeGreeting =
      hour < 12 ? 'Good Morning!' : hour < 17 ? 'Good Afternoon!' : 'Good Evening!';
    const message = `${timeGreeting} ${greetings[greetingIndex]}`;
    greetingIndex = (greetingIndex + 1) % greetings.length;

    welcomeBannerText.textContent = message;
    welcomeBanner.classList.add('active');

    toastMessage.textContent = message;
    toast.classList.add('show');

    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => {
      toast.classList.remove('show');
    }, 3600);
  }

  sayHelloBtn.addEventListener('click', showWelcomeGreeting);

  /* =========================================================
     5. SCROLL PROGRESS, PARALLAX & ACTIVE NAV LINK
  ========================================================= */
  const progressBar = document.getElementById('scroll-progress');
  const orbs = document.querySelectorAll('.parallax-orb');
  const sections = document.querySelectorAll('main section[id]');

  function handleScroll() {
    const scrollTop = window.scrollY;
    const docHeight = document.documentElement.scrollHeight - window.innerHeight;
    const scrollPercent = docHeight > 0 ? (scrollTop / docHeight) * 100 : 0;
    progressBar.style.width = `${scrollPercent}%`;

    orbs.forEach((orb) => {
      const speed = parseFloat(orb.dataset.speed) || 0.1;
      orb.style.transform = `translateY(${scrollTop * speed}px)`;
    });

    let currentSectionId = 'home';
    sections.forEach((section) => {
      const sectionTop = section.offsetTop - 130;
      if (scrollTop >= sectionTop) {
        currentSectionId = section.getAttribute('id');
      }
    });

    navLinks.forEach((link) => {
      link.classList.toggle('active', link.getAttribute('href') === `#${currentSectionId}`);
    });
  }

  window.addEventListener('scroll', handleScroll, { passive: true });
  handleScroll();

  /* =========================================================
     6. SCROLL REVEAL & SKILL PROGRESS BARS
  ========================================================= */
  const revealElements = document.querySelectorAll('.reveal');
  const skillBars = document.querySelectorAll('.progress-fill');

  const observer = new IntersectionObserver(
    (entries) => {
      entries.forEach((entry) => {
        if (entry.isIntersecting) {
          entry.target.classList.add('visible');

          entry.target.querySelectorAll('.progress-fill').forEach((bar) => {
            bar.style.width = bar.dataset.width;
          });
          if (entry.target.classList.contains('progress-fill')) {
            entry.target.style.width = entry.target.dataset.width;
          }

          observer.unobserve(entry.target);
        }
      });
    },
    { threshold: 0.14 }
  );

  revealElements.forEach((el) => observer.observe(el));
  skillBars.forEach((bar) => observer.observe(bar));

  /* =========================================================
     7. PROJECT DETAILS MODAL
  ========================================================= */
  const projectsData = {
    festive: {
      tag: 'Project 01',
      title: 'Festive Eid',
      img: 'https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEjF7hp6qOkR-qoUTOpq3zkI7FYcoRKUIBjCuPidxrtHNaoMSeBrShY-OEhfhiObsh6wW2iecBH7K4t7J3rUwid64XgdqczY3vQ7Nzgj4ASX2jBS64FbFkxPCCnbXO2rhyphenhyphenn_wee9VmYYn-ygqHOdkSPVAu22G9OH6kRYdrUqwNDYgCyObKXiQUN-MRBFOaMY/s320/WhatsApp%20Image%202026-11-26%20at%2011.15.00%20AM.jpeg',
      desc: 'A festive celebration web project crafted with seasonal styling, greeting visuals, and responsive layout structure.',
      features: [
        'Festive Eid theme & visual presentation',
        'Responsive design for mobile & desktop screens',
        'Built with HTML, CSS & interactive styling'
      ]
    },
    attendance: {
      tag: 'Project 02',
      title: 'Smart Attendance Management System',
      img: 'https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEhILtv5TVbrOYYqX3TK4TvB-PkiSEfAb105RRZ0YbkQ6EDKkor3lJ6Dy1VVhv_eSpm4qSEu0-KNEysNARvntookhOi48FO1Uf_-Dps8HvH1LDmUCqUVo7Me4IUiIGzSF4WRr9zm2tIOUCRSQUBxfuSb8FUG4TNSxqBnFbwBHFhCljxPzY9CbfTtX3xLN4Zy/s320/WhatsApp%20Image%202026-11-26%20at%2011.15.00%20AM.jpeg',
      desc: 'A practical system created to organize student attendance records, simplify tracking, and improve record accuracy.',
      features: [
        'Structured student attendance tracking workflow',
        'Clear record organization & easy management',
        'Developed as a practical academic/lab project'
      ]
    }
  };

  const modal = document.getElementById('project-modal');
  const modalClose = document.getElementById('modal-close');
  const modalImg = document.getElementById('modal-img');
  const modalTag = document.getElementById('modal-tag');
  const modalTitle = document.getElementById('modal-title');
  const modalDesc = document.getElementById('modal-desc');
  const modalFeatures = document.getElementById('modal-features');

  window.openProjectModal = function (key) {
    const data = projectsData[key];
    if (!data) return;

    modalImg.src = data.img;
    modalImg.alt = data.title;
    modalTag.textContent = data.tag;
    modalTitle.textContent = data.title;
    modalDesc.textContent = data.desc;
    modalFeatures.innerHTML = data.features
      .map((item) => `<li><i class="fa-solid fa-circle-check"></i><span>${item}</span></li>`)
      .join('');

    modal.classList.add('open');
    modal.setAttribute('aria-hidden', 'false');
  };

  function closeProjectModal() {
    modal.classList.remove('open');
    modal.setAttribute('aria-hidden', 'true');
  }

  modalClose.addEventListener('click', closeProjectModal);
  modal.addEventListener('click', (e) => {
    if (e.target === modal) closeProjectModal();
  });

  /* =========================================================
     8. COPY CONTACT INFO & CONTACT FORM SUBMISSION
  ========================================================= */
  window.copyText = function (text, buttonEl) {
    navigator.clipboard.writeText(text).then(() => {
      const icon = buttonEl.querySelector('i');
      icon.classList.replace('fa-copy', 'fa-check');
      toastMessage.textContent = `Copied: ${text}`;
      toast.classList.add('show');
      clearTimeout(toastTimer);
      toastTimer = setTimeout(() => {
        toast.classList.remove('show');
        icon.classList.replace('fa-check', 'fa-copy');
      }, 2200);
    });
  };

  const contactForm = document.getElementById('contact-form');
  const formFeedback = document.getElementById('form-feedback');

  contactForm.addEventListener('submit', (e) => {
    e.preventDefault();
    const name = document.getElementById('sender-name').value.trim();
    formFeedback.textContent = `Thank you, ${name}! Your message has been recorded.`;
    contactForm.reset();
  });
});