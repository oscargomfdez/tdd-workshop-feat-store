package org.kata.store.domain;

/*
 * TODO: Tests unitarios de Order y de su flujo de estados.
 *
 * Empieza aquí: es la parte sin dependencias, la más fácil para arrancar el ciclo Red -> Green -> Refactor.
 *
 * Ideas de tests (uno por comportamiento, de uno en uno):
 *   - shouldStartInDraftStatus
 *   - shouldMoveFromDraftToProcessed
 *   - shouldNotSkipFromDraftToDispatched
 *   - shouldNotChangeStatusWhenDelivered
 *   - shouldRejectPriceLowerOrEqualThanZero  (prueba con @ParameterizedTest y @ValueSource)
 *
 * Recuerda:
 *   - Patrón AAA: // Arrange, // Act, // Assert.
 *   - Haz un commit en rojo, otro en verde y otro tras refactorizar.
 */

import java.math.BigDecimal;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    public void shouldStartInDraftStatus() {

        // Arrange
        Order order = new Order("order-1", "user-1", new BigDecimal(("25.50")));

        // Act
        OrderStatus status = order.getStatus();

        // Assert
        assertEquals(OrderStatus.DRAFT, status);

    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -10})
    public void shouldRejectPriceLowerOrEqualThanZero(double price) {

        assertThrows(IllegalArgumentException.class, () -> new Order("order-1", "user-1", BigDecimal.valueOf(price)));

    }

    @Test
    public void shouldMoveFromDraftToProcessed() {

        // Arrange
        Order order = new Order("order-1", "user-1", new BigDecimal(("25.50")));

        // Act
        order.changeStatus(OrderStatus.PROCESSED);

        // Assert
        assertEquals(OrderStatus.PROCESSED, order.getStatus());

    }

    @Test
    public void shouldNotSkipFromDraftToDispatched() {

        // Arrange
        Order order = new Order("order-1", "user-1", new BigDecimal(("25.50")));

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> order.changeStatus(OrderStatus.DISPATCHED));

    }

    @Test
    public void shouldNotChangeStatusWhenDelivered() {

        // Arrange
        Order order = new Order("order-1", "user-1", new BigDecimal(("25.50")));

        order.changeStatus(OrderStatus.PROCESSED);
        order.changeStatus(OrderStatus.DISPATCHED);
        order.changeStatus(OrderStatus.DELIVERED);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> order.changeStatus(OrderStatus.DRAFT));

    }

    @Test
    void shouldRejectNullPrice() {
        assertThrows(IllegalArgumentException.class, () ->
                new Order("order-1", "user-1", null)
        );
    }

}
