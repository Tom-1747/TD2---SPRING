package com.example.demo.model;

public class Student {

    private String reference;
    private String firstName;
    private String lastName;

    public Student() {}

    public Student(String reference, String firstName, String lastName) {
        this.reference = reference;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getReference() {
        return reference;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
