package com.user.user.dto;

import java.time.LocalDateTime;

public class UserDocumentDTO {
    private Long docId;
    private String docType;
    private String docUrl;
    private LocalDateTime uploadedAt;

    // Getters and Setters
    public Long getDocId() { return docId; }
    public void setDocId(Long docId) { this.docId = docId; }

    public String getDocType() { return docType; }
    public void setDocType(String docType) { this.docType = docType; }

    public String getDocUrl() { return docUrl; }
    public void setDocUrl(String docUrl) { this.docUrl = docUrl; }

    public LocalDateTime getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }
}