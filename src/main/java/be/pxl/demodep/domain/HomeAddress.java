package be.pxl.demodep.domain;

public class HomeAddress {
    private String street;
    private String zipCode;
    private String city;

    public HomeAddress(String street, String zipCode, String city) {
        this.street = street;
        this.zipCode = zipCode;
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public String getZipCode() {
        return zipCode;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return street + " " + zipCode + " " + city;
    }
}
