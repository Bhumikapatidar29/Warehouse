// =============================
// PRELOADER
// =============================

window.addEventListener("load", () => {

    const loader = document.getElementById("loader");

    setTimeout(() => {

        loader.style.opacity = "0";

        loader.style.visibility = "hidden";

    }, 800);

});

// =============================
// SCROLL TO TOP
// =============================

const scrollBtn = document.getElementById("scrollTop");

window.addEventListener("scroll", () => {

    if (window.scrollY > 300) {

        scrollBtn.style.display = "flex";

    } else {

        scrollBtn.style.display = "none";

    }

});

scrollBtn.addEventListener("click", () => {

    window.scrollTo({

        top: 0,

        behavior: "smooth"

    });

});

// =============================
// HEADER SHADOW
// =============================

const header = document.querySelector("header");

window.addEventListener("scroll", () => {

    if (window.scrollY > 40) {

        header.style.boxShadow = "0 10px 30px rgba(0,0,0,.08)";

    } else {

        header.style.boxShadow = "none";

    }

});

// =============================
// ACTIVE NAV LINK
// =============================

const sections = document.querySelectorAll("section");

const navLinks = document.querySelectorAll("nav ul li a");

window.addEventListener("scroll", () => {

    let current = "";

    sections.forEach(section => {

        const sectionTop = section.offsetTop - 120;

        if (window.scrollY >= sectionTop) {

            current = section.getAttribute("id");

        }

    });

    navLinks.forEach(link => {

        link.classList.remove("active");

        if (link.getAttribute("href") === "#" + current) {

            link.classList.add("active");

        }

    });

});

// =============================
// SCROLL ANIMATION
// =============================

const observer = new IntersectionObserver((entries) => {

    entries.forEach(entry => {

        if (entry.isIntersecting) {

            entry.target.classList.add("show");

        }

    });

}, {

    threshold: .15

});

document.querySelectorAll(".feature-card,.module-card,.work-card,.tech-item,.about-container,.hero-container,.contact-wrapper,.project-card")
.forEach(el => observer.observe(el));

// =============================
// HERO FLOAT EFFECT
// =============================

const hero = document.querySelector(".hero-placeholder");

document.addEventListener("mousemove", (e) => {

    if (!hero) return;

    let x = (window.innerWidth / 2 - e.pageX) / 45;

    let y = (window.innerHeight / 2 - e.pageY) / 45;

    hero.style.transform = `rotateY(${x}deg) rotateX(${-y}deg)`;

});

document.addEventListener("mouseleave", () => {

    if (!hero) return;

    hero.style.transform = "rotateY(0deg) rotateX(0deg)";

});

// =============================
// CONTACT FORM
// =============================

const form = document.querySelector(".contact form");

if (form) {

    form.addEventListener("submit", (e) => {

        e.preventDefault();

        alert("Thank you! Your message has been received.");

        form.reset();

    });

}