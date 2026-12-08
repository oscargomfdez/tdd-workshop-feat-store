package org.kata.store.domain;

/*
 * TODO: Tests unitarios de User.
 *
 * Ideas de tests:
 *   - shouldCreateUserWithIdNameAndSurname
 *   - shouldRejectEmptyName
 *   - shouldRejectNullSurname
 *
 * Pista: assertThrows(...) te devuelve la excepción, así puedes comprobar también su mensaje.
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class UserTest {

    @Test
    public void shouldCreateUserWithIdNameAndSurname() {

        // Arrange
        User user = new User("user-1", "Óscar", "Gómez");

        // Act & Assert
        assertEquals("user-1", user.getId());
        assertEquals("Óscar", user.getName());
        assertEquals("Gómez", user.getSurname());
    }

}
