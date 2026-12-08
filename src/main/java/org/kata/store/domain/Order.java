package org.kata.store.domain;

/*
 * TODO: Pedido de la tienda.
 *
 * Datos: id de pedido, id de usuario, estado (OrderStatus) y precio.
 *
 * Requisitos (escribe primero el test de cada uno):
 *   - Un pedido nuevo empieza en estado DRAFT.
 *   - El precio tiene que ser mayor que 0.
 *   - Cambia de estado siguiendo el flujo descrito en OrderStatus.
 *
 * Pista: para el precio, piensa en los casos límite (0, negativo, decimales).
 * Un @ParameterizedTest te ahorra repetir tests casi iguales.
 */

import java.math.BigDecimal;

public class Order {

    // Fields
    private final String id;
    private final String userId;
    private final BigDecimal price;
    private OrderStatus status = OrderStatus.DRAFT;


    // Constructors
    /**
     * Constructor for objects of class Order with id, userId and price, starting in DRAFT status
     *
     * @param id represents the new value for the id field
     * @param userId represents the new value for the userId field
     * @param price represents the new value for the price field
     */
    public Order(String id, String userId, BigDecimal price) {

        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }

        this.id = id;
        this.userId = userId;
        this.price = price;

    }


    // Getters
    /**
     * Returns the current value of the status field
     *
     * @return The current value of the status field
     */
    public OrderStatus getStatus() {

        return status;

    }


    // Bussines logic
    public void changeStatus(OrderStatus newStatus) {

        if (status == OrderStatus.DRAFT && newStatus != OrderStatus.PROCESSED) {
            throw new IllegalStateException("Cannot skip order status");
        }

        if (status == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Delivered order cannot change status");
        }

        if (status == OrderStatus.DRAFT && newStatus == OrderStatus.PROCESSED) {
            status = newStatus;
        }

        if (status == OrderStatus.PROCESSED && newStatus == OrderStatus.DISPATCHED) {
            status = newStatus;
        }

        if (status == OrderStatus.DISPATCHED && newStatus == OrderStatus.DELIVERED) {
            status = newStatus;
        }

    }

}
