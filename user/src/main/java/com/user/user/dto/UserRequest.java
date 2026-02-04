package com.user.user.dto;

import com.user.user.entity.Gender;
import org.springframework.web.multipart.MultipartFile; // Make sure this import exists
import java.time.LocalDate;
import java.util.List;

public class UserRequest {
    private String username;
    private LocalDate dob;
    private Integer age;
    private Gender gender;
    private String communicationLanguage;
    private MultipartFile photo;
    private List<MultipartFile> documents;
    private List<String> documentTypes;
    private List<AddressRequest> addresses;

    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }

    public String getCommunicationLanguage() { return communicationLanguage; }
    public void setCommunicationLanguage(String communicationLanguage) {
        this.communicationLanguage = communicationLanguage;
    }

    public MultipartFile getPhoto() { return photo; }
    public void setPhoto(MultipartFile photo) { this.photo = photo; }

    public List<MultipartFile> getDocuments() { return documents; }
    public void setDocuments(List<MultipartFile> documents) { this.documents = documents; }

    public List<String> getDocumentTypes() { return documentTypes; }
    public void setDocumentTypes(List<String> documentTypes) { this.documentTypes = documentTypes; }

    public List<AddressRequest> getAddresses() { return addresses; }
    public void setAddresses(List<AddressRequest> addresses) { this.addresses = addresses; }
}