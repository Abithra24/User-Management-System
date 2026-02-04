package com.user.user.dto;

import com.user.user.entity.Gender;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UserDTO {
    private Long userId;
    private String username;
    private LocalDate dob;
    private Integer age;
    private Gender gender;
    private String communicationLanguage;
    private String photoUrl;
    private List<UserAddressDTO> addresses = new ArrayList<>();
    private List<UserDocumentDTO> documents = new ArrayList<>();

    // Constructors
    public UserDTO() {}

    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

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

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public List<UserAddressDTO> getAddresses() { return addresses; }
    public void setAddresses(List<UserAddressDTO> addresses) { this.addresses = addresses; }

    public List<UserDocumentDTO> getDocuments() { return documents; }
    public void setDocuments(List<UserDocumentDTO> documents) { this.documents = documents; }
}