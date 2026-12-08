package org.kata.store.service;

/*
 * TODO: Tests unitarios de UserService con Mockito.
 *
 * El UserRepository es una dependencia: aquí se sustituye por un mock, nunca por la implementación real.
 *
 * Ideas de tests:
 *   - shouldSaveNewUser                      -> verify(userRepository).save(...)
 *   - shouldRejectUserWithDuplicatedId       -> stub: when(...).thenReturn(true) + assertThrows
 *   - shouldNotSaveUserWithDuplicatedId      -> verify(userRepository, never()).save(any())
 *
 * Pista: puedes crear los mocks con mock(UserRepository.class) o con
 * @ExtendWith(MockitoExtension.class) y @Mock.
 */

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.kata.store.domain.User;
import org.kata.store.repository.UserRepository;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Test
    public void shouldSaveNewUser() {

        // Arrange
        UserService userService = new UserService(userRepository);
        User user = new User("user-1", "Oscar", "Gomez");

        // Act
        userService.registerUser(user);

        // Assert
        verify(userRepository).save(user);

    }

    @Test
    void shouldRejectUserWithDuplicatedId() {
        // Arrange
        UserService userService = new UserService(userRepository);
        User user = new User("user-1", "Oscar", "Gomez");

        when(userRepository.existsById("user-1")).thenReturn(true);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
                userService.registerUser(user)
        );
        verify(userRepository, never()).save(user);
    }

    @Test
    void shouldNotSaveUserWithDuplicatedId() {
        // Arrange
        UserService userService = new UserService(userRepository);
        User user = new User("user-1", "Oscar", "Gomez");

        when(userRepository.existsById("user-1")).thenReturn(true);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> userService.registerUser(user));
        verify(userRepository, never()).save(user);
    }

}
