package com.MemeArchive.MemeArchive.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "memes")
public class Meme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "meme_id")
    private Long id;

    @Column(name = "catalog_id", unique = true, length = 40)
    private String catalogId;

    @NotBlank(message = "Meme name is required")
    @Column(name = "meme_name", nullable = false, length = 150)
    private String name;

    @Column(name = "era", length = 80)
    private String era;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "specimen_note", columnDefinition = "TEXT")
    private String specimenNote;

    @NotBlank(message = "Origin story is required")
    @Column(name = "origin", columnDefinition = "TEXT", nullable = false)
    private String origin;

    @NotBlank(message = "Cultural meaning is required")
    @Column(name = "meaning", columnDefinition = "TEXT", nullable = false)
    private String meaning;

    @NotNull(message = "First documented year is required")
    @Column(name = "first_documented_year", nullable = false)
    private Integer firstDocumentedYear;

    @Column(name = "popularization_year")
    private Integer popularizationYear;

    @Column(name = "featured", nullable = false)
    private Boolean featured = false;

    @Column(name = "tags", length = 300)
    private String tags;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    private Category category;

    @OneToMany(mappedBy = "meme", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Source> sources = new ArrayList<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Meme() {
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCatalogId() {
        return catalogId;
    }

    public void setCatalogId(String catalogId) {
        this.catalogId = catalogId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEra() {
        return era;
    }

    public void setEra(String era) {
        this.era = era;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getSpecimenNote() {
        return specimenNote;
    }

    public void setSpecimenNote(String specimenNote) {
        this.specimenNote = specimenNote;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getMeaning() {
        return meaning;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    public Integer getFirstDocumentedYear() {
        return firstDocumentedYear;
    }

    public void setFirstDocumentedYear(Integer firstDocumentedYear) {
        this.firstDocumentedYear = firstDocumentedYear;
    }

    public Integer getPopularizationYear() {
        return popularizationYear;
    }

    public void setPopularizationYear(Integer popularizationYear) {
        this.popularizationYear = popularizationYear;
    }

    public Boolean getFeatured() {
        return featured;
    }

    public void setFeatured(Boolean featured) {
        this.featured = featured;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public List<Source> getSources() {
        return sources;
    }

    public void setSources(List<Source> sources) {
        this.sources = sources;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
