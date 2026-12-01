/* =========================================================
   MEMEARCHIVE — REST API ADAPTER (PRESERVES ORIGINAL UI SCHEMA)
   ========================================================= */

const API_BASE = '/api';

function normalizeBackendMeme(raw) {
    if (!raw) return null;

    const categoryName = raw.category && typeof raw.category === 'object'
        ? raw.category.name
        : (raw.category || 'Uncategorized');

    const categoryId = raw.category && typeof raw.category === 'object'
        ? raw.category.id
        : (raw.categoryId || null);

    let tagsList = [];
    if (Array.isArray(raw.tags)) {
        tagsList = raw.tags;
    } else if (typeof raw.tags === 'string' && raw.tags.trim().length > 0) {
        tagsList = raw.tags.split(',').map(t => t.trim()).filter(Boolean);
    }

    const sourcesList = Array.isArray(raw.sources)
        ? raw.sources.map(s => ({
            id: s.id,
            title: s.sourceTitle || s.title || 'Reference Source',
            url: s.sourceUrl || s.url || '#',
            description: s.description || ''
        }))
        : [];

    const firstYear = Number(raw.firstDocumentedYear) || 2000;
    const peakYear = Number(raw.popularizationYear) || firstYear;

    return {
        id: raw.id,
        catalogId: raw.catalogId || `ARC-${firstYear}-${String(raw.id).padStart(3, '0')}`,
        name: raw.name || 'Untitled Artifact',
        era: raw.era || `${Math.floor(firstYear / 10) * 10}s`,
        firstDocumentedYear: firstYear,
        popularizationYear: peakYear,
        category: categoryName,
        categoryId: categoryId,
        featured: Boolean(raw.featured),
        favourites: typeof raw.favourites === 'number' ? raw.favourites : 0,
        imageUrl: raw.imageUrl || 'https://images.unsplash.com/photo-1518791841217-8f162f1e1131?auto=format&fit=crop&w=900&q=80',
        specimenNote: raw.specimenNote || raw.origin || '',
        origin: raw.origin || '',
        meaning: raw.meaning || '',
        tags: tagsList,
        sources: sourcesList
    };
}

function applyLiveCounts(memes, counts) {
    return memes.map(raw => {
        const m = normalizeBackendMeme(raw);
        if (counts && typeof counts[m.id] === 'number') {
            m.favourites = counts[m.id];
        }
        return m;
    });
}

const MemeArchiveAPI = {
    async fetchFavouriteCounts() {
        try {
            const res = await fetch(`${API_BASE}/favourites/counts`);
            if (!res.ok) return {};
            return await res.json();
        } catch {
            return {};
        }
    },

    async fetchAllMemes(params = {}) {
        const query = new URLSearchParams();
        if (params.keyword && params.keyword.trim()) query.set('keyword', params.keyword.trim());
        if (params.categoryId) query.set('categoryId', params.categoryId);
        if (params.era && params.era.trim()) query.set('era', params.era.trim());

        const url = query.toString() ? `${API_BASE}/memes?${query.toString()}` : `${API_BASE}/memes`;
        const [res, counts] = await Promise.all([
            fetch(url),
            this.fetchFavouriteCounts()
        ]);
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        return applyLiveCounts(data, counts);
    },

    async fetchFeaturedMemes() {
        const [res, counts] = await Promise.all([
            fetch(`${API_BASE}/memes/featured`),
            this.fetchFavouriteCounts()
        ]);
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        return applyLiveCounts(data, counts);
    },

    async fetchTimelineMemes() {
        const [res, counts] = await Promise.all([
            fetch(`${API_BASE}/memes/timeline`),
            this.fetchFavouriteCounts()
        ]);
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        return applyLiveCounts(data, counts);
    },

    async fetchMemeById(id) {
        const [res, counts] = await Promise.all([
            fetch(`${API_BASE}/memes/${encodeURIComponent(id)}`),
            this.fetchFavouriteCounts()
        ]);
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        const m = normalizeBackendMeme(data);
        if (counts && typeof counts[m.id] === 'number') {
            m.favourites = counts[m.id];
        }
        return m;
    },

    async fetchCategories() {
        const res = await fetch(`${API_BASE}/categories`);
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        return await res.json();
    },

    async createCategory(name, description = '') {
        const res = await fetch(`${API_BASE}/categories`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            credentials: 'same-origin',
            body: JSON.stringify({ name, description })
        });
        const data = await res.json();
        if (!res.ok) throw new Error(data.error || `HTTP ${res.status}`);
        return data;
    },

    async createMeme(payload, categoryId) {
        const url = categoryId
            ? `${API_BASE}/memes?categoryId=${encodeURIComponent(categoryId)}`
            : `${API_BASE}/memes`;
        const res = await fetch(url, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            credentials: 'same-origin',
            body: JSON.stringify(payload)
        });
        const data = await res.json();
        if (!res.ok) throw new Error(data.error || `HTTP ${res.status}`);
        return normalizeBackendMeme(data);
    },

    async deleteMeme(id) {
        const res = await fetch(`${API_BASE}/memes/${encodeURIComponent(id)}`, {
            method: 'DELETE',
            credentials: 'same-origin'
        });
        const data = await res.json();
        if (!res.ok) throw new Error(data.error || `HTTP ${res.status}`);
        return data;
    },

    async register(username, email, password) {
        const res = await fetch(`${API_BASE}/auth/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            credentials: 'same-origin',
            body: JSON.stringify({ username, email, password })
        });
        const data = await res.json();
        if (!res.ok) throw new Error(data.error || `HTTP ${res.status}`);
        return data;
    },

    async login(identifier, password) {
        const res = await fetch(`${API_BASE}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            credentials: 'same-origin',
            body: JSON.stringify({ identifier, password })
        });
        const data = await res.json();
        if (!res.ok) throw new Error(data.error || `HTTP ${res.status}`);
        return data;
    },

    async logout() {
        const res = await fetch(`${API_BASE}/auth/logout`, {
            method: 'POST',
            credentials: 'same-origin'
        });
        return await res.json();
    },

    async getCurrentUser() {
        try {
            const res = await fetch(`${API_BASE}/auth/me`, {
                credentials: 'same-origin'
            });
            if (!res.ok) return { authenticated: false };
            return await res.json();
        } catch {
            return { authenticated: false };
        }
    },

    async updateMeme(id, payload, categoryId) {
        const url = categoryId
            ? `${API_BASE}/memes/${encodeURIComponent(id)}?categoryId=${encodeURIComponent(categoryId)}`
            : `${API_BASE}/memes/${encodeURIComponent(id)}`;
        const res = await fetch(url, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            credentials: 'same-origin',
            body: JSON.stringify(payload)
        });
        const data = await res.json();
        if (!res.ok) throw new Error(data.error || `HTTP ${res.status}`);
        return normalizeBackendMeme(data);
    },

    async addSource(memeId, sourceTitle, sourceUrl, description = '') {
        const res = await fetch(`${API_BASE}/memes/${encodeURIComponent(memeId)}/sources`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            credentials: 'same-origin',
            body: JSON.stringify({ sourceTitle, sourceUrl, description })
        });
        const data = await res.json();
        if (!res.ok) throw new Error(data.error || `HTTP ${res.status}`);
        return data;
    },

    async askHistorian(message, memeId = null) {
        const res = await fetch(`${API_BASE}/chat`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            credentials: 'same-origin',
            body: JSON.stringify({ message, memeId })
        });
        const data = await res.json();
        if (!res.ok) throw new Error(data.error || `HTTP ${res.status}`);
        return data;
    },

    async fetchUserFavourites() {
        try {
            const res = await fetch(`${API_BASE}/favourites`, {
                credentials: 'same-origin'
            });
            if (!res.ok) return { memeIds: [], memes: [] };
            return await res.json();
        } catch {
            return { memeIds: [], memes: [] };
        }
    },

    async toggleFavourite(memeId) {
        const res = await fetch(`${API_BASE}/favourites/${encodeURIComponent(memeId)}/toggle`, {
            method: 'POST',
            credentials: 'same-origin'
        });
        if (res.status === 401) {
            const err = new Error('AUTH_REQUIRED');
            err.status = 401;
            throw err;
        }
        const data = await res.json();
        if (!res.ok) throw new Error(data.error || `HTTP ${res.status}`);
        return data;
    }
};