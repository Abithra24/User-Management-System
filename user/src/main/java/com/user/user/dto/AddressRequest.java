package com.user.user.dto;

public class AddressRequest {
    private String addressType;
    private String addrLine;
    private String state;
    private String city;
    private String country;

    // Constructors
    public AddressRequest() {}

    public AddressRequest(String addressType, String addrLine, String state, String city, String country) {
        this.addressType = addressType;
        this.addrLine = addrLine;
        this.state = state;
        this.city = city;
        this.country = country;
    }

    // Getters and Setters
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