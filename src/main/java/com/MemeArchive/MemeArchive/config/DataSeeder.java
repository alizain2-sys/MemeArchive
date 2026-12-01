package com.MemeArchive.MemeArchive.config;

import com.MemeArchive.MemeArchive.model.Category;
import com.MemeArchive.MemeArchive.model.Meme;
import com.MemeArchive.MemeArchive.model.Source;
import com.MemeArchive.MemeArchive.model.User;
import com.MemeArchive.MemeArchive.repository.CategoryRepository;
import com.MemeArchive.MemeArchive.repository.MemeRepository;
import com.MemeArchive.MemeArchive.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final MemeRepository memeRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(CategoryRepository categoryRepository,
                      MemeRepository memeRepository,
                      UserRepository userRepository,
                      PasswordEncoder passwordEncoder) {
        this.categoryRepository = categoryRepository;
        this.memeRepository = memeRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByUsernameIgnoreCase("admin")) {
            User admin = new User(
                    "admin",
                    "admin@memearchive.org",
                    passwordEncoder.encode("admin123"),
                    "ADMIN"
            );
            userRepository.save(admin);
        }

        if (memeRepository.count() > 0) {
            return;
        }
        Category earlyWeb = categoryRepository.save(
                new Category("Early Web & GIFs", "Pre-social media animations, Flash loops, and Web 1.0 viral artifacts.")
        );
        Category baitSwitch = categoryRepository.save(
                new Category("Bait & Switch", "Deceptive hyperlinks and audio-visual pranks designed to surprise viewers.")
        );
        Category adviceAnimals = categoryRepository.save(
                new Category("Advice Animals & Doge", "Impact-font image macros and early 2010s forum humor templates.")
        );
        Category reactionMacros = categoryRepository.save(
                new Category("Reaction & Object Labeling", "Multi-panel templates and expressive reaction stills used as visual metaphors.")
        );

        Meme hamster = new Meme();
        hamster.setCatalogId("ARC-1998-001");
        hamster.setName("The Hampster Dance");
        hamster.setEra("1990s Web 1.0");
        hamster.setImageUrl("https://images.unsplash.com/photo-1425082661705-1834bfd09dca?auto=format&fit=crop&w=800&q=80");
        hamster.setSpecimenNote("One of the earliest single-serving viral websites on the commercial internet, built on GeoCities with tiled animated GIFs and a sped-up Disney sample.");
        hamster.setOrigin("Created in August 1998 by Canadian art student Deidre LaCarte as a GeoCities page featuring rows of animated hamster GIFs set to a sped-up loop of 'Whistle-Stop' by Roger Miller.");
        hamster.setMeaning("Demonstrated that simple, absurd audiovisual loops could achieve global virality before social media feeds or video platforms existed.");
        hamster.setFirstDocumentedYear(1998);
        hamster.setPopularizationYear(1999);
        hamster.setFeatured(true);
        hamster.setTags("geocities,gif,web1.0,early-viral,loop");
        hamster.setCategory(earlyWeb);
        hamster.setSources(List.of(
                new Source(hamster, "Know Your Meme — Hampster Dance", "https://knowyourmeme.com/memes/hampster-dance", "Historical documentation of the 1998 GeoCities page and chart single."),
                new Source(hamster, "Wayback Machine Archive", "https://web.archive.org", "Preserved snapshots of early GeoCities single-serving sites.")
        ));

        Meme rickroll = new Meme();
        rickroll.setCatalogId("ARC-2007-002");
        rickroll.setName("Rickrolling");
        rickroll.setEra("2000s Forum Era");
        rickroll.setImageUrl("https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4?auto=format&fit=crop&w=800&q=80");
        rickroll.setSpecimenNote("The definitive internet bait-and-switch prank: disguising Rick Astley's 1987 synth-pop hit behind deceptive hyperlinks.");
        rickroll.setOrigin("Evolved in May 2007 on 4chan's /v/ board from 'duckrolling', when a user linked Rick Astley's 'Never Gonna Give You Up' music video disguised as a Grand Theft Auto IV trailer.");
        rickroll.setMeaning("Established hyperlink misdirection as a core internet prank grammar and crossed into mainstream pop culture.");
        rickroll.setFirstDocumentedYear(2007);
        rickroll.setPopularizationYear(2008);
        rickroll.setFeatured(true);
        rickroll.setTags("bait-and-switch,4chan,youtube,prank,music");
        rickroll.setCategory(baitSwitch);
        rickroll.setSources(List.of(
                new Source(rickroll, "Know Your Meme — Rickroll", "https://knowyourmeme.com/memes/rickroll", "Timeline tracing duckrolling to the 2007 GTA IV trailer prank.")
        ));

        Meme doge = new Meme();
        doge.setCatalogId("ARC-2010-003");
        doge.setName("Doge");
        doge.setEra("2010s Image Macros");
        doge.setImageUrl("https://images.unsplash.com/photo-1583511655857-d19b40a7a54e?auto=format&fit=crop&w=800&q=80");
        doge.setSpecimenNote("Kabosu the Shiba Inu paired with multicolored Comic Sans internal monologue fragments ('such wow', 'very archive').");
        doge.setOrigin("Originated from a February 2010 blog photo of rescue Shiba Inu Kabosu taken by Japanese kindergarten teacher Atsuko Sato, later paired with broken-English Comic Sans captions on Tumblr and Reddit in 2013.");
        doge.setMeaning("Broke away from rigid top-text/bottom-text Advice Animal templates by introducing scattered, lowercase Comic Sans inner-monologue syntax.");
        doge.setFirstDocumentedYear(2010);
        doge.setPopularizationYear(2013);
        doge.setFeatured(true);
        doge.setTags("shiba-inu,kabosu,comic-sans,tumblr,reddit");
        doge.setCategory(adviceAnimals);
        doge.setSources(List.of(
                new Source(doge, "Know Your Meme — Doge", "https://knowyourmeme.com/memes/doge", "Origins of Kabosu's 2010 photograph and 2013 Tumblr/Reddit explosion.")
        ));

        Meme distractedBf = new Meme();
        distractedBf.setCatalogId("ARC-2015-004");
        distractedBf.setName("Distracted Boyfriend");
        distractedBf.setEra("2010s Image Macros");
        distractedBf.setImageUrl("https://images.unsplash.com/photo-1516589178581-6cd7833ae3b2?auto=format&fit=crop&w=800&q=80");
        distractedBf.setSpecimenNote("Spanish stock photograph transformed into the canonical object-labeling metaphor template of the late 2010s.");
        distractedBf.setOrigin("Captured in Girona, Spain in November 2015 by stock photographer Antonio Guillem; went viral in August 2017 after Twitter and Reddit users labeled the three figures as competing priorities.");
        distractedBf.setMeaning("Popularized 'object labeling' memes, where stock photography acts as a visual diagram for relatable everyday dilemmas.");
        distractedBf.setFirstDocumentedYear(2015);
        distractedBf.setPopularizationYear(2017);
        distractedBf.setFeatured(true);
        distractedBf.setTags("object-labeling,stock-photo,twitter,template");
        distractedBf.setCategory(reactionMacros);
        distractedBf.setSources(List.of(
                new Source(distractedBf, "Know Your Meme — Distracted Boyfriend", "https://knowyourmeme.com/memes/distracted-boyfriend", "Documentation of Antonio Guillem's 2015 iStock photo and 2017 viral spread.")
        ));

        Meme womanCat = new Meme();
        womanCat.setCatalogId("ARC-2019-005");
        womanCat.setName("Woman Yelling at a Cat");
        womanCat.setEra("2010s Image Macros");
        womanCat.setImageUrl("https://images.unsplash.com/photo-1514888286974-6c03e2ca1dba?auto=format&fit=crop&w=800&q=80");
        womanCat.setSpecimenNote("Two-panel juxtaposition pairing reality-TV melodrama with Smudge the cat's deadpan confusion over a plate of vegetables.");
        womanCat.setOrigin("Combined a 2011 screenshot of Taylor Armstrong from 'The Real Housewives of Beverly Hills' with a June 2018 Tumblr photo of Smudge the cat, merged in a May 2019 Twitter post.");
        womanCat.setMeaning("Showcased remix culture by uniting two unrelated images years apart into an iconic call-and-response dialogue format.");
        womanCat.setFirstDocumentedYear(2019);
        womanCat.setPopularizationYear(2019);
        womanCat.setFeatured(false);
        womanCat.setTags("two-panel,smudge-cat,remix,reaction,twitter");
        womanCat.setCategory(reactionMacros);
        womanCat.setSources(List.of(
                new Source(womanCat, "Know Your Meme — Woman Yelling at a Cat", "https://knowyourmeme.com/memes/woman-yelling-at-a-cat", "History of the 2019 Twitter pairing of Taylor Armstrong and Smudge.")
        ));

        Meme bernieMittens = new Meme();
        bernieMittens.setCatalogId("ARC-2021-006");
        bernieMittens.setName("Bernie Sanders' Mittens");
        bernieMittens.setEra("2020s Short-Form");
        bernieMittens.setImageUrl("https://images.unsplash.com/photo-1517849845537-4d257902454a?auto=format&fit=crop&w=800&q=80");
        bernieMittens.setSpecimenNote("Candid inauguration photograph that became an instant cutout photoshop template across global art, cinema, and gaming scenes.");
        bernieMittens.setOrigin("Photographed on January 20, 2021 by Brendan Smialowski at the U.S. Presidential Inauguration, showing Senator Bernie Sanders seated cross-armed in a parka and recycled-wool mittens.");
        bernieMittens.setMeaning("Demonstrated how transparent PNG cutouts allow internet communities to insert a single relatable mood into infinite cultural contexts within hours.");
        bernieMittens.setFirstDocumentedYear(2021);
        bernieMittens.setPopularizationYear(2021);
        bernieMittens.setFeatured(false);
        bernieMittens.setTags("cutout,photoshop,2021,template,viral");
        bernieMittens.setCategory(reactionMacros);
        bernieMittens.setSources(List.of(
                new Source(bernieMittens, "Know Your Meme — Bernie Sanders Sitting in a Chair", "https://knowyourmeme.com/memes/bernie-sanders-sitting-in-a-chair", "Overview of the January 2021 inauguration photo and PNG generator wave.")
        ));

        memeRepository.saveAll(List.of(hamster, rickroll, doge, distractedBf, womanCat, bernieMittens));
    }
}
