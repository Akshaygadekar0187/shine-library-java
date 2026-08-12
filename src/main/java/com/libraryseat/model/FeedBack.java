package com.libraryseat.model;

import jakarta.persistence.*;

@Entity
@Table(name = "feedback")
public class FeedBack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String feedback;

    public FeedBack() {
    }

    public FeedBack(String name, String feedback) {
        this.name = name;
        this.feedback = feedback;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFeedBack() {
        return feedback;
    }

    public void setFeedBack(String feedback) {
        this.feedback = feedback;
    }
}
