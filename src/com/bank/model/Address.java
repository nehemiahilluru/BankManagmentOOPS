
package com.bank.model;

import com.bank.util.Validator;

public class Address {

    private String street = "NA";
    private String city = "NA";
    private String state = "NA";
    private String pincode = "NA";

    // Constructor
    public Address(String street, String city,
                   String state, String pincode) {
        setStreet(street);
        setCity(city);
        setState(state);
        setPincode(pincode);
    }

    // Getters
    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getPincode() {
        return pincode;
    }

    // Setters
    public boolean setStreet(String street) {

        if (Validator.isNotEmpty(street)) {
            this.street = street.trim();
            return true;
        }

        return false;
    }

    public boolean setCity(String city) {

        if (Validator.isNotEmpty(city)) {
            this.city = city.trim();
            return true;
        }

        return false;
    }

    public boolean setState(String state) {

        if (Validator.isNotEmpty(state)) {
            this.state = state.trim();
            return true;
        }

        return false;
    }

    public boolean setPincode(String pincode) {

        if (Validator.isValidPincode(pincode)) {
            this.pincode = pincode;
            return true;
        }

        return false;
    }

    @Override
    public String toString() {

        return street + ", " + city + ", "
                + state + " - " + pincode;
    }
}
