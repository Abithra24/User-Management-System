package com.user.user.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_address")
public class UserAddress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addrId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AddressType addressType;

    @Column(nullable = false)
    private String addrLine;

    private String state;
    private String city;
    private String country;

    // Constructors
    public UserAddress() {}

    public UserAddress(AddressType addressType, String addrLine, String state,
                       String city, String country) {
        this.addressType = addressType;
        this.addrLine = addrLine;
        this.state = state;
        this.city = city;
        this.country = country;
    }

    // Getters and Setters
    public Long getAddrId() { return addrId; }
    public void setAddrId(Long addrId) { this.addrId = addrId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public AddressType getAddressType() { return addressType; }
    public void setAddressType(AddressType addressType) { this.addressType = addressType; }

    public String getAddrLine() { return addrLine; }
    public void setAddrLine(String addrLine) { this.addrLine = addrLine; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}