
package com.bank.model;

public interface Reportable {

    // Abstract method
    String generateStatement();

    // Default method
    default void printStatement() {

        System.out.println(generateStatement());
    }
}
