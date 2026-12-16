
package com.bank.model;

import com.bank.util.Validator;

public class Customer {

    private static int idCounter = 1000;

    private final int customerId;

    private String name = "NA";
    private String phone = "0000000000";
    private String email = "NA";

    private Address address;

    // Parameterized constructor
    public Customer(String name, String phone, String email, Address address) {

        customerId = ++idCounter;

        setName(name);
        setPhone(phone);
        setEmail(email);
        setAddress(address);
    }

    // Constructor overloading
    public Customer(String name, String phone) {

        this(name, phone, "not-provided@gmail.com",
             new Address("NA", "NA", "NA", "000000"));
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public Address getAddress() {
        return address;
    }

    // Setters with validation
    public boolean setName(String name) {

        if (Validator.isValidName(name)) {
            this.name = name.trim();
            return true;
        }

        return false;
    }

    public boolean setPhone(String phone) {

        if (Validator.isValidPhone(phone)) {
            this.phone = phone;
            return true;
        }

        return false;
    }

    public boolean setEmail(String email) {

        if (Validator.isValidEmail(email)) {
            this.email = email.trim();
            return true;
        }

        return false;
    }

    public boolean setAddress(Address address) {

        if (address != null) {
            this.address = address;
            return true;
        }

        return false;
    }

    // Object class method
    @Override
    public String toString() {

        return "Customer ID: " + customerId
                + "\nName: " + name
                + "\nPhone: " + phone
                + "\nEmail: " + email
                + "\nAddress: " + address;
    }

    // Object class method
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj instanceof Customer) {

            Customer other = (Customer) obj;

            return this.customerId == other.customerId;
        }

        return false;
    }

    // Object class method
    @Override
    public int hashCode() {
        return customerId;
    }
}
