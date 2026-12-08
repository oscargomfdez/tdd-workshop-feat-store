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
import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    public void shouldRejectEmptyName() {

        // Arrange
        String id = "user-1";
        String name = "";
        String surname = "Gómez";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new User(id, name, surname));

    }

    @Test
    public void shouldRejectNullName() {

        // Arrange
        String id = "user-1";
        String name = null;
        String surname = "Gómez";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new User(id, name, surname));

    }

    @Test
    public void shouldRejectEmptySurname() {

        // Arrange
        String id = "user-1";
        String name = "Óscar";
        String surname = "";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new User(id, name, surname));

    }

    @Test
    public void shouldRejectNullSurname() {

        // Arrange
        String id = "user-1";
        String name = "Óscar";
        String surname = null;

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new User(id, name, surname));

    }

}
