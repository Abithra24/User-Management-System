package com.user.user.dto;

public class UserAddressDTO {
    private Long addrId;
    private String addressType;
    private String addrLine;
    private String state;
    private String city;
    private String country;

    // Getters and Setters
    public Long getAddrId() { return addrId; }
    public void setAddrId(Long addrId) { this.addrId = addrId; }

    public String getAddressType() { return addressType; }
    public void setAddressType(String addressType) { this.addressType = addressType; }

    public String getAddrLine() { return addrLine; }
    public void setAddrLine(String addrLine) { this.addrLine = addrLine; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}