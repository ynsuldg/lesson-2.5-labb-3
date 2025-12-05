package se.iths.yunus.jdbc.model;

import java.sql.Date;

public class Person {

    private Integer personId;
    private String firstName;
    private String lastName;
    private Date dob;
    private Double income;

    public Person(Integer id, String firstName, String lastName, Date dob, Double income) {
        this.personId = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
    }

    public Person(String firstName, String lastName, Date dob, Double income) {
        this(null, firstName, lastName, dob, income);
    }

    public Integer getPersonId() {
        return personId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Date getDob() {
        return dob;
    }

    public Double getIncome() {
        return income;
    }
}