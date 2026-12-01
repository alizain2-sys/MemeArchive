/* =========================================================
   MEMEARCHIVE — SHARED NAVIGATION & FOOTER COMPONENTS
   ========================================================= */

let currentSessionUser = null;

async function fetchSessionUser() {
    try {
        const res = await fetch('/api/auth/me', { credentials: 'same-origin' });
        if (!res.ok) return { authenticated: false };
        return await res.json();
    } catch {
        return { authenticated: false };
    }
}

async function handleLogout() {
    await fetch('/api/auth/logout', { method: 'POST', credentials: 'same-origin' });
    window.location.href = 'index.html';
}

function renderNavbar(activePage = '') {
    const navContainer = document.getElementById('navbar-root');
    if (!navContainer) return;

    const baseLinks = [
        { id: 'explore', label: 'Explore', href: 'explore.html' },
        { id: 'timeline', label: 'Timeline', href: 'timeline.html' },
        { id: 'chatbot', label: 'AI Historian', href: 'chatbot.html' }
    ];

    const buildLinksHtml = (links) => links.map(link => {
        const isActive = activePage === link.id;
        return `
            <a href="${link.href}"
               class="text-xs tracking-wide transition-colors ${
                   isActive
                       ? 'text-white font-medium border-b border-amber-300 pb-0.5'
                       : 'text-zinc-400 hover:text-zinc-100'
               }">
                ${link.label}
            </a>
        `;
    }).join('');

    navContainer.innerHTML = `
        <header class="sticky top-0 z-50 border-b border-white/[0.07] bg-[#121212]/90 backdrop-blur-md">
            <div class="max-w-7xl mx-auto px-4 sm:px-8 h-16 flex items-center justify-between gap-4">
                
                <!-- Left Navigation Links -->
                <nav id="desktop-nav-links" class="hidden md:flex items-center gap-7">
                    ${buildLinksHtml(baseLinks)}
                </nav>

                <!-- Center Circular Archive Stamp + Quick Search -->
                <div class="flex items-center gap-4">
                    <a href="index.html" class="group flex items-center gap-2.5" title="MemeArchive Home">
                        <div class="w-9 h-9 rounded-full border border-zinc-500/80 flex items-center justify-center bg-zinc-900 group-hover:border-amber-300 transition-colors">
                            <span class="font-serif-editorial italic text-base text-zinc-100 tracking-tight">files</span>
                        </div>
                        <span class="font-mono-archive text-xs uppercase tracking-[0.2em] text-zinc-300 hidden sm:inline">
                            MemeArchive
                        </span>
                    </a>

                    <a href="explore.html"
                       class="hidden sm:flex items-center gap-2 px-3 py-1.5 rounded-full bg-white/[0.04] hover:bg-white/[0.08] border border-white/[0.08] text-xs text-zinc-400 transition-colors">
                        <i data-lucide="search" class="w-3.5 h-3.5 text-zinc-400"></i>
                        <span class="font-mono-archive text-[11px]">search index...</span>
                    </a>
                </div>

                <!-- Right Auth & Mobile Toggle -->
                <div class="flex items-center gap-4">
                    <div id="nav-auth-controls" class="flex items-center gap-4">
                        <a href="login.html" class="text-xs text-zinc-400 hover:text-white transition-colors">
                            Log in
                        </a>
                        <a href="register.html"
                           class="text-xs px-3.5 py-1.5 rounded-full bg-zinc-100 text-zinc-950 font-medium hover:bg-amber-200 transition-colors">
                            Sign up
                        </a>
                    </div>
                    <button id="mobile-menu-btn" class="md:hidden p-1.5 text-zinc-400 hover:text-white" aria-label="Open Menu">
                        <i data-lucide="menu" class="w-5 h-5"></i>
                    </button>
                </div>
            </div>

            <!-- Mobile Dropdown Menu -->
            <div id="mobile-menu" class="hidden md:hidden border-t border-white/[0.07] bg-[#161618] px-6 py-4 space-y-3">
                <div id="mobile-nav-links" class="flex flex-col space-y-2.5">
                    ${buildLinksHtml(baseLinks)}
                </div>
            </div>
        </header>
    `;

    const menuBtn = document.getElementById('mobile-menu-btn');
    const mobileMenu = document.getElementById('mobile-menu');
    if (menuBtn && mobileMenu) {
        menuBtn.addEventListener('click', () => {
            mobileMenu.classList.toggle('hidden');
        });
    }

    fetchSessionUser().then(session => {
        currentSessionUser = session && session.authenticated ? session : null;
        if (!currentSessionUser) return;

        const isAdmin = currentSessionUser.role === 'ADMIN';
        if (isAdmin) {
            const adminLinks = [...baseLinks, { id: 'admin', label: 'Admin', href: 'admin.html' }];
            const desktopNav = document.getElementById('desktop-nav-links');
            const mobileNav = document.getElementById('mobile-nav-links');
            if (desktopNav) desktopNav.innerHTML = buildLinksHtml(adminLinks);
            if (mobileNav) mobileNav.innerHTML = buildLinksHtml(adminLinks);

            const footerLinks = document.getElementById('footer-nav-links');
            if (footerLinks && !footerLinks.querySelector('a[href="admin.html"]')) {
                footerLinks.insertAdjacentHTML(
                    'beforeend',
                    `<a href="admin.html" class="text-amber-300 hover:text-amber-200 transition-colors">Curator Desk</a>`
                );
            }
        }

        const authControls = document.getElementById('nav-auth-controls');
        if (authControls) {
            const roleBadge = isAdmin
                ? `<span class="px-2 py-0.5 rounded bg-amber-300/15 border border-amber-300/40 text-amber-300 text-[10px]">ADMIN</span>`
                : '';
            authControls.innerHTML = `
                <div class="flex items-center gap-2 font-mono-archive text-xs text-zinc-300">
                    <span>@${currentSessionUser.username}</span>
                    ${roleBadge}
                </div>
                <button onclick="handleLogout()"
                        class="text-xs px-3 py-1.5 rounded-full border border-white/15 text-zinc-300 hover:border-red-400/60 hover:text-red-300 transition-colors">
                    Log out
                </button>
            `;
        }
    });
}

function renderFooter() {
    const footerContainer = document.getElementById('footer-root');
    if (!footerContainer) return;

    footerContainer.innerHTML = `
        <footer class="border-t border-white/[0.07] mt-24 py-12 px-4 sm:px-8 bg-[#0e0e10]">
            <div class="max-w-7xl mx-auto flex flex-col md:flex-row items-start md:items-center justify-between gap-6">
                <div>
                    <div class="flex items-center gap-2.5">
                        <span class="w-2 h-2 rounded-full bg-emerald-400 animate-pulse"></span>
                        <span class="font-mono-archive text-xs uppercase tracking-widest text-zinc-300">
                            MemeArchive // Digital Culture Repository
                        </span>
                    </div>
                    <p class="text-xs text-zinc-500 mt-2 font-mono-archive">
                        "The internet forgets. We archive." — Preserving viral artifacts, origins & cultural context.
                    </p>
                </div>

                <div id="footer-nav-links" class="flex flex-wrap items-center gap-6 text-xs font-mono-archive text-zinc-400">
                    <a href="index.html" class="hover:text-zinc-200 transition-colors">Desk</a>
                    <a href="explore.html" class="hover:text-zinc-200 transition-colors">Catalog</a>
                    <a href="timeline.html" class="hover:text-zinc-200 transition-colors">Timeline</a>
                    <a href="chatbot.html" class="hover:text-zinc-200 transition-colors">AI Historian</a>
                </div>
            </div>
        </footer>
    `;
}

document.addEventListener('DOMContentLoaded', () => {
    if (window.lucide) {
        lucide.createIcons();
    }
});