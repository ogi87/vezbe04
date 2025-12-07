/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import domain.City;
import domain.Gender;
import domain.Person;

public class PersonUtil {

    public static List<Person> getPersons() {
        List<Person> persons = new ArrayList<>();

        persons.add(new Person("Pera", "Peric", LocalDate.of(1998, 2, 2), new City(11000l, "Beograd"), Gender.MALE, Boolean.FALSE));
        persons.add(new Person("Laza", "Lazic", LocalDate.of(1978, 11, 11), new City(11000l, "Beograd"), Gender.MALE, Boolean.TRUE));
        persons.add(new Person("Jana", "Janic", LocalDate.of(1956, 2, 2), new City(11000l, "Beograd"), Gender.FEMALE, Boolean.FALSE));
        persons.add(new Person("Ana", "Anic", LocalDate.of(1958, 8, 15), new City(11000l, "Beograd"), Gender.FEMALE, Boolean.TRUE));
        persons.add(new Person("Igor", "Igic", LocalDate.of(2000, 3, 7), new City(11000l, "Beograd"), Gender.MALE, Boolean.FALSE));
        persons.add(new Person("Sofija", "Sofic", LocalDate.of(2005, 2, 2), new City(11000l, "Beograd"), Gender.MALE, Boolean.TRUE));

        return persons;
    }
}
