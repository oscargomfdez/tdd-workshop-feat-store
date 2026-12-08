package org.kata.store.domain;

/*
 * TODO: Usuario de la tienda.
 *
 * Datos: id, nombre y apellidos.
 *
 * Requisitos (escribe primero el test de cada uno):
 *   - El nombre y los apellidos son obligatorios: ni nulos ni vacíos.
 *   - Si no se cumple, se lanza una excepción con un mensaje claro.
 */
public class User {

    // Fields
    private final String id;
    private final String name;
    private final String surname;


    // Constructors
    /**
     * Constructor for objects of class Order with id, name and surname
     *
     * @param id the unique identifier of the user
     * @param name the first name of the user
     * @param surname the surname of the user
     * @throws IllegalArgumentException if {@code name} or {@code surname} is {@code null} or empty
     */
    public User(String id, String name, String surname) {

        // Preconditions
        validateRequiredField(name, "Name");
        validateRequiredField(surname, "Surname");

        // Main algorithms
        this.id = id;
        this.name = name;
        this.surname = surname;

    }


    // Getters
    /**
     * Returns the current value of the id field
     *
     * @return The current value of the id field
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the current value of the name field
     *
     * @return The current value of the name field
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the current value of the surname field
     *
     * @return The current value of the surname field
     */
    public String getSurname() {
        return surname;
    }


    // Helper methods
    /**
     * Validates that a required text field is neither {@code null} nor empty.
     *
     * @param value the field value to validate
     * @param fieldName the logical name of the field used in the exception message
     * @throws IllegalArgumentException if {@code value} is {@code null} or empty
     */
    private void validateRequiredField(String value, String fieldName) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be null or empty"
            );
        }
    }

}
