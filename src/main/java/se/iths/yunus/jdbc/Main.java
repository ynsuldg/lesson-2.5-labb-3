package se.iths.yunus.jdbc;

import se.iths.yunus.jdbc.dao.PersonDAO;
import se.iths.yunus.jdbc.dao.PersonDAOImpl;
import se.iths.yunus.jdbc.model.Person;

import java.sql.Date;

public class Main {

    public static void main(String[] args) {

        PersonDAO dao = new PersonDAOImpl();

        dao.insert(new Person("Yunus", "Uludag", Date.valueOf("1993-06-28"), 48000.0));

        dao.findAll().forEach(p ->
                System.out.println(p.getPersonId() + " " + p.getFirstName() + " " + p.getLastName())
        );
    }
}