package org.kata.store.service;

/*
 * TODO: Registro de pedidos.
 *
 * Requisitos (escribe primero el test de cada uno):
 *   - Crear un pedido para un usuario: queda en estado DRAFT.
 *   - No se puede crear un pedido para un usuario que no existe: se lanza una excepción.
 *   - No se puede crear un pedido con precio menor o igual que 0: se lanza una excepción.
 *   - Avanzar un pedido al siguiente estado (DRAFT -> PROCESSED -> DISPATCHED -> DELIVERED).
 *   - No se puede saltar un estado, retroceder ni cambiar un pedido entregado: se lanza una excepción.
 *
 * Pista: recibe UserRepository y OrderRepository por constructor.
 *   - Stub: when(userRepository.existsById(...)).thenReturn(false) para probar el usuario inexistente.
 *   - Mock: verify(orderRepository).save(...) para comprobar que el pedido se guarda.
 */

import org.kata.store.domain.*;
import org.kata.store.repository.*;

import java.math.BigDecimal;

public class OrderService {

    // Fields
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;


    // Constructors
    /**
     * Constructor for objects of class {@code OrderService} with the given repositories.
     *
     * @param userRepository the repository used to verify users
     * @param orderRepository the repository used to persist orders
     */
    public OrderService(UserRepository userRepository, OrderRepository orderRepository) {

        this.userRepository = userRepository;
        this.orderRepository = orderRepository;

    }

    // Business Logic
    /**
     * Creates a new {@link Order} in {@code DRAFT} status for an existing user
     * and saves it through {@link OrderRepository}.
     *
     * @param orderId the order identifier
     * @param userId the identifier of the user placing the order
     * @param price the order price
     * @return the created {@link Order}
     * @throws IllegalArgumentException if the user does not exist
     */
    public Order createOrder(String orderId, String userId, BigDecimal price) {

        // Preconditions
        if (!userRepository.existsById(userId)) {
            throw new IllegalArgumentException("User with id " + userId + " does not exist");
        }

        // Main algorithms
        Order order = new Order(orderId, userId, price);
        orderRepository.save(order);
        return order;
    }

    /**
     * Advances an order to the requested next status and saves it.
     *
     * @param order order whose status must change
     * @param newStatus next status to assign
     */
    public void advanceOrder(Order order, OrderStatus newStatus) {

        order.changeStatus(newStatus);

        orderRepository.save(order);

    }

}
