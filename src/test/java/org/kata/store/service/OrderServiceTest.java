package org.kata.store.service;

/*
 * TODO: Tests unitarios de OrderService con Mockito.
 *
 * UserRepository y OrderRepository son dependencias: se sustituyen por dobles de prueba.
 *
 * Ideas de tests:
 *   - shouldCreateOrderInDraftForExistingUser      -> stub del usuario existente + verify del save
 *   - shouldRejectOrderForUnknownUser              -> stub: existe = false + assertThrows
 *   - shouldNotSaveOrderWhenUserDoesNotExist       -> verify(orderRepository, never()).save(any())
 *   - shouldRejectOrderWithInvalidPrice
 *   - shouldAdvanceOrderToNextStatus
 *   - shouldRejectInvalidStatusTransition
 *
 * Recuerda la diferencia:
 *   - Stub: la dependencia devuelve un valor fijo y compruebas el resultado (estado).
 *   - Mock: compruebas con verify que el servicio llamó a la dependencia (comportamiento).
 */

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.kata.store.domain.*;
import org.kata.store.repository.*;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private OrderRepository orderRepository;

    @Test
    public void shouldCreateOrderInDraftForExistingUser() {

        // Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);

        when(userRepository.existsById("user-1")).thenReturn(true);

        // Act
        Order order = orderService.createOrder("order-1", "user-1", new BigDecimal("25.50"));

        // Assert
        assertEquals(OrderStatus.DRAFT, order.getStatus());
        verify(userRepository).existsById("user-1");
        verify(orderRepository).save(order);

    }

    @Test
    public void shouldRejectOrderForUnknownUser() {

        // Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);

        when(userRepository.existsById("unknown-user")).thenReturn(false);

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> orderService.createOrder("order-1", "unknown-user", new BigDecimal("25.50")));

    }

    @Test
    public void shouldNotSaveOrderWhenUserDoesNotExist() {

        // Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);

        when(userRepository.existsById("unknown-user")).thenReturn(false);

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> orderService.createOrder("order-1", "unknown-user", new BigDecimal("25.50")));

        verify(orderRepository, never()).save(org.mockito.ArgumentMatchers.any(Order.class));

    }

    @Test
    public void shouldRejectOrderWithInvalidPrice() {

        // Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);

        when(userRepository.existsById("user-1")).thenReturn(true);

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> orderService.createOrder("order-1", "user-1", BigDecimal.ZERO));

        verify(orderRepository, never()).save(org.mockito.ArgumentMatchers.any(Order.class));

    }

    @Test
    public void shouldAdvanceOrderToNextStatus() {

        // Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);

        Order order = new Order("order-1", "user-1", new BigDecimal("25.50"));

        // Act
        orderService.advanceOrder(order, OrderStatus.PROCESSED);

        // Assert
        assertEquals(OrderStatus.PROCESSED, order.getStatus());
        verify(orderRepository).save(order);

    }

    @Test
    public void shouldRejectInvalidStatusTransition() {

        // Arrange
        OrderService orderService = new OrderService(userRepository, orderRepository);

        Order order = new Order("order-1", "user-1", new BigDecimal("25.50"));

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> orderService.advanceOrder(order, OrderStatus.DISPATCHED));

        verify(orderRepository, never()).save(org.mockito.ArgumentMatchers.any(Order.class));

    }

}
