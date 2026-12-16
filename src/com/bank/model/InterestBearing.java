
package com.bank.model;

public interface InterestBearing {

    // Calculate interest without changing balance
    double calculateInterest();

    // Calculate and credit interest
    int addInterest();
}
