package com.w1954069.csa_cw_final.dao;

import com.w1954069.csa_cw_final.model.Person;

import java.util.ArrayList;
import java.util.List;

public class PersonDAO {

    // List of persons
    private static List<Person> persons = new ArrayList<>();

    // Add some initial data
    static {
        persons.add(new Person("123","John Doe", "johndoe@example.com", "123 Main St"));
    }

    // Get all persons
    public List<Person> getAllPersons() {
        return new ArrayList<>(persons); // Return a copy to prevent direct modification of the internal list
    }

    // Get person by ID
    public Person getPerson(int index) {
        validateIndex(index);
        return persons.get(index);
    }

    // Add a new person
    public void addPerson(Person person) {
        persons.add(person);
    }

    // Update person
    public void updatePerson(int index, Person person) {
        validateIndex(index);
        persons.set(index, person);
    }

    // Delete person
    public void deletePerson(int index) {
        validateIndex(index);
        persons.remove(index);
    }

    // Validate index
    private void validateIndex(int index) {
        if (index < 0 || index >= persons.size()) {
            throw new IllegalArgumentException("Invalid index");
        }
    }
}
