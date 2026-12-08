package org.kata.store;

/*
 * TODO: Prueba de integración (repositorio en memoria obligatorio, TestContainers opcional).
 *
 * A diferencia de los tests unitarios, aquí NO se usan mocks: se conectan las piezas reales
 * (servicios + repositorios) y se prueba un flujo completo. Por ejemplo:
 *
 *   dar de alta un usuario -> crear un pedido -> avanzarlo hasta DELIVERED -> comprobar su estado final
 *
 * Opciones:
 *   - Repositorios en memoria (lo mínimo).
 *   - Extra: repositorios con PostgreSQL probados con Testcontainers
 *     (@Testcontainers, @Container y PostgreSQLContainer; las dependencias ya están en el pom.xml).
 *
 * Las clases que terminan en IT las ejecuta maven-failsafe-plugin con `mvn verify`, no con `mvn test`.
 */



import org.junit.jupiter.api.Test;
import org.kata.store.domain.*;
import org.kata.store.repository.*;
import org.kata.store.service.*;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class OrderRegistryIT {

    @Test
    void shouldRegisterUserCreateOrderAndDeliverIt() {

        // Arrange
        InMemoryUserRepository userRepository = new InMemoryUserRepository();
        InMemoryOrderRepository orderRepository = new InMemoryOrderRepository();

        UserService userService = new UserService(userRepository);
        OrderService orderService = new OrderService(userRepository, orderRepository);

        User user = new User("user-1", "Oscar", "Gomez");

        // Act
        userService.registerUser(user);

        Order order = orderService.createOrder("order-1", "user-1", new BigDecimal("25.50"));

        orderService.advanceOrder(order, OrderStatus.PROCESSED);
        orderService.advanceOrder(order, OrderStatus.DISPATCHED);
        orderService.advanceOrder(order, OrderStatus.DELIVERED);

        // Assert
        assertEquals(OrderStatus.DELIVERED, order.getStatus());
        assertTrue(orderRepository.contains(order));

    }

    /**
     * In-memory implementation of UserRepository for integration testing.
     */
    private static class InMemoryUserRepository implements UserRepository {

        private final Set<String> userIds = new HashSet<>();

        /**
         * Saves a user identifier in memory.
         *
         * @param user user to save
         */
        @Override
        public void save(User user) {
            userIds.add(user.getId());
        }

        /**
         * Checks whether a user identifier exists.
         *
         * @param id identifier to search
         * @return true if the user exists
         */
        @Override
        public boolean existsById(String id) {
            return userIds.contains(id);
        }

    }

    /**
     * In-memory implementation of OrderRepository for integration testing.
     */
    private static class InMemoryOrderRepository implements OrderRepository {

        private final List<Order> orders = new ArrayList<>();

        /**
         * Saves an order in memory.
         *
         * @param order order to save
         */
        @Override
        public void save(Order order) {
            orders.add(order);
        }

        /**
         * Checks whether the given order has been saved.
         *
         * @param order order to search
         * @return true if the order exists in the repository
         */
        public boolean contains(Order order) {
            return orders.contains(order);
        }

    }

}
