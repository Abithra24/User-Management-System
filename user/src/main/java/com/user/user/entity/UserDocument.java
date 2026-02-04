package com.user.user.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_documents")
public class UserDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long docId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String docType;

    @Column(nullable = false)
    private String docUrl;

    @Column(nullable = false)
    private LocalDateTime uploadedAt;

    // Constructors
    public UserDocument() {
        this.uploadedAt = LocalDateTime.now();
    }

    public UserDocument(String docType, String docUrl) {
        this();
        this.docType = docType;
        this.docUrl = docUrl;
    }

    // Getters and Setters
    public Long getDocId() { return docId; }
    public void setDocId(Long docId) { this.docId = docId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getDocType() { return docType; }
    public void setDocType(String docType) { this.docType = docType; }

    public String getDocUrl() { return docUrl; }
    public void setDocUrl(String docUrl) { this.docUrl = docUrl; }

    public LocalDateTime getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }
}