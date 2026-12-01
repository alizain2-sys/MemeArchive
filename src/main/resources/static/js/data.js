/* =========================================================
   MEMEARCHIVE — SAMPLE ARCHIVAL DATASET (PHASE 1)
   Will be replaced by REST API calls (/api/memes) in Phase 5
   ========================================================= */

const MEME_ARCHIVE_DATA = [
    {
        id: 1,
        catalogId: "ARC-1998-001",
        name: "Hampster Dance",
        era: "1990s Web 1.0",
        firstDocumentedYear: 1998,
        popularizationYear: 1999,
        category: "Early Web & GIFs",
        featured: true,
        favourites: 142,
        imageUrl: "https://images.unsplash.com/photo-1425082661705-1834bfd09dca?auto=format&fit=crop&w=900&q=80",
        specimenNote: "GeoCities single-serving webpage featuring rows of looping animated rodent GIFs set to a sped-up sample of Roger Miller's 'Whistle-Stop'.",
        origin: "Created in August 1998 by Canadian art student Deidre LaCarte on GeoCities as part of a traffic competition with her sister.",
        meaning: "Represents the pure, non-commercial absurdity of early personal homepages before algorithmic feeds existed.",
        tags: ["Web 1.0", "GeoCities", "Looping Audio", "Viral Pioneer", "1990s"],
        sources: [
            { title: "Know Your Meme — Hampster Dance Entry", url: "https://knowyourmeme.com/memes/hampster-dance" },
            { title: "Wayback Machine — 1999 GeoCities Snapshot", url: "https://web.archive.org" }
        ]
    },
    {
        id: 2,
        catalogId: "ARC-2007-014",
        name: "Rickrolling",
        era: "2000s Forum Era",
        firstDocumentedYear: 2007,
        popularizationYear: 2008,
        category: "Bait & Switch",
        featured: true,
        favourites: 318,
        imageUrl: "https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4?auto=format&fit=crop&w=900&q=80",
        specimenNote: "Hyperlink misdirection redirecting unsuspecting users to Rick Astley's 1987 music video 'Never Gonna Give You Up'.",
        origin: "Evolved from the 4chan 'duckroll' prank in May 2007 when a user disguised a link to the Grand Theft Auto IV trailer.",
        meaning: "Established disguised-link trolling as a universal internet rite of passage, culminating in a 2008 Macy's Thanksgiving Parade appearance.",
        tags: ["Bait & Switch", "4chan", "Music Video", "Classic", "2000s"],
        sources: [
            { title: "Time Magazine — Top 10 Internet Memes", url: "https://time.com" },
            { title: "Know Your Meme — Rickroll", url: "https://knowyourmeme.com/memes/rickroll" }
        ]
    },
    {
        id: 3,
        catalogId: "ARC-2013-042",
        name: "Doge (Kabosu)",
        era: "2010s Social Era",
        firstDocumentedYear: 2010,
        popularizationYear: 2013,
        category: "Animal & Whimsical",
        featured: true,
        favourites: 409,
        imageUrl: "https://images.unsplash.com/photo-1583511655857-d19b40a7a54e?auto=format&fit=crop&w=900&q=80",
        specimenNote: "2010 photograph of rescue Shiba Inu Kabosu surrounded by multi-colored Comic Sans internal monologues ('such archive', 'very history').",
        origin: "Photographed by Japanese kindergarten teacher Atsuko Sato on February 13, 2010; exploded on Tumblr and Reddit's r/SuperShibe in 2013.",
        meaning: "Pioneered broken-English internal monologue syntax and later inspired an entire cryptocurrency and decade of derivative dog memes.",
        tags: ["Shiba Inu", "Comic Sans", "Tumblr", "Reddit", "2010s"],
        sources: [
            { title: "Atsuko Sato's Original Blog Post (2010)", url: "https://kabosu112.exblog.jp" },
            { title: "The Verge — Oral History of Doge", url: "https://theverge.com" }
        ]
    },
    {
        id: 4,
        catalogId: "ARC-2015-089",
        name: "Distracted Boyfriend",
        era: "2010s Social Era",
        firstDocumentedYear: 2015,
        popularizationYear: 2017,
        category: "Object Labeling",
        featured: false,
        favourites: 275,
        imageUrl: "https://images.unsplash.com/photo-1516589178581-6cd7833ae3b2?auto=format&fit=crop&w=900&q=80",
        specimenNote: "Stock photograph captured in Girona, Spain by Antonio Guillem, repurposed into a three-part visual metaphor template.",
        origin: "Uploaded to iStock in November 2015; gained viral traction in August 2017 on Twitter and Facebook as an object-labeling macro.",
        meaning: "Demonstrates how sterile commercial stock photography can be transformed into a universal grammar for divided attention and shifting priorities.",
        tags: ["Stock Photo", "Object Labeling", "Twitter", "Template", "2010s"],
        sources: [
            { title: "Wired — Interview with Photographer Antonio Guillem", url: "https://wired.com" }
        ]
    },
    {
        id: 5,
        catalogId: "ARC-2019-112",
        name: "Woman Yelling at a Cat",
        era: "2010s Social Era",
        firstDocumentedYear: 2019,
        popularizationYear: 2019,
        category: "Reaction & Mashup",
        featured: true,
        favourites: 364,
        imageUrl: "https://images.unsplash.com/photo-1514888286974-6c03e2ca1dba?auto=format&fit=crop&w=900&q=80",
        specimenNote: "Two-panel juxtaposition combining a 2011 reality TV frame with Smudge the cat sitting bewildered behind a plate of vegetables.",
        origin: "Combined on Twitter by user @MISSINGEGIRL on May 1, 2019, merging a frame from The Real Housewives of Beverly Hills with a 2018 Tumblr cat photo.",
        meaning: "Exemplifies the two-panel 'emotional accusation vs. unbothered confusion' dichotomy that dominated late-2010s social media.",
        tags: ["Two-Panel", "Cat Meme", "Mashup", "Twitter", "2010s"],
        sources: [
            { title: "Know Your Meme — Woman Yelling at a Cat", url: "https://knowyourmeme.com" }
        ]
    },
    {
        id: 6,
        catalogId: "ARC-2020-156",
        name: "Bernie Sanders' Mittens",
        era: "2020s Post-Irony",
        firstDocumentedYear: 2021,
        popularizationYear: 2021,
        category: "Photoshop Cutout",
        featured: false,
        favourites: 290,
        imageUrl: "https://images.unsplash.com/photo-1544650039-22886fbb4323?auto=format&fit=crop&w=900&q=80",
        specimenNote: "AP wire photograph of Senator Bernie Sanders bundled in a winter parka and upcycled wool mittens at the 2021 U.S. Inauguration.",
        origin: "Captured by AFP photographer Brendan Smialowski on January 20, 2021, and instantly turned into an interactive Google Street View cutout generator.",
        meaning: "Captured collective pandemic-era fatigue and pragmatism, spawning thousands of historical and pop-culture composite edits within hours.",
        tags: ["Cutout", "Current Events", "Photoshop", "2020s", "Viral"],
        sources: [
            { title: "Rolling Stone — The Story Behind Bernie's Mittens", url: "https://rollingstone.com" }
        ]
    }
];
