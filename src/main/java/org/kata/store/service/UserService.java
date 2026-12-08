package org.kata.store.service;

/*
 * TODO: Alta de usuarios.
 *
 * Requisitos (escribe primero el test de cada uno):
 *   - Se puede dar de alta un usuario con id, nombre y apellidos.
 *   - No se puede dar de alta un usuario con un id que ya existe: se lanza una excepción.
 *
 * Pista: recibe el UserRepository por constructor. Así, en el test, puedes pasarle un mock.
 */

import org.kata.store.domain.User;
import org.kata.store.repository.UserRepository;

public class UserService {

    // Fields
    private final UserRepository userRepository;

    // Constructors
    /**
     * Constructor for objects of class {@code UserService} with the given {@link UserRepository}.
     *
     * @param userRepository the repository used to persist users
     */
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    // Business Logic
    /**
     * Registers or saves a {@link User} through the repository.
     *
     * @param user the {@link User} to save
     */
    public void registerUser(User user) {

        if (userRepository.existsById(user.getId())) {
            throw new IllegalArgumentException("User with id " + user.getId() + " already exists");
        }

        userRepository.save(user);

    }

}
