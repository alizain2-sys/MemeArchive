package com.MemeArchive.MemeArchive.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "sources")
public class Source {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "source_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "meme_id", nullable = false)
    @JsonBackReference
    private Meme meme;

    @NotBlank(message = "Source title is required")
    @Column(name = "source_title", nullable = false, length = 200)
    private String sourceTitle;

    @NotBlank(message = "Source URL is required")
    @Column(name = "source_url", nullable = false, length = 500)
    private String sourceUrl;

    @Column(name = "description", length = 500)
    private String description;

    public Source() {
    }

    public Source(Meme meme, String sourceTitle, String sourceUrl, String description) {
        this.meme = meme;
        this.sourceTitle = sourceTitle;
        this.sourceUrl = sourceUrl;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Meme getMeme() {
        return meme;
    }

    public void setMeme(Meme meme) {
        this.meme = meme;
    }

    public String getSourceTitle() {
        return sourceTitle;
    }

    public void setSourceTitle(String sourceTitle) {
        this.sourceTitle = sourceTitle;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
