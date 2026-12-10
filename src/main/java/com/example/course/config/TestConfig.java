package com.example.course.config;

import com.example.course.entities.Category;
import com.example.course.entities.Order;
import com.example.course.entities.User;
import com.example.course.entities.enums.OrderStatus;
import com.example.course.repositories.CategoryRepository;
import com.example.course.repositories.OrderRepository;
import com.example.course.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Arrays;

@RestController
@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final CategoryRepository categoryRepository;

    public TestConfig(UserRepository userRepository, OrderRepository orderRepository, CategoryRepository categoryRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        User user = User.builder()
                .id(null)
                .name("Maria")
                .email("maria@gmail.com")
                .password("12345")
                .phone("97777777")
                .build();
        User user2 = User.builder()
                .id(null)
                .name("Alex")
                .email("alex@gmail.com")
                .password("12345")
                .phone("98888888")
                .build();
        Order order = Order.builder()
                .id(null)
                .moment(Instant.parse("2019-06-20T19:53:07Z"))//o horário tem que ser nesse formato para se adaptar com o horário da máquina do usuário que abrir o banco de dados!
                .orderStatus(OrderStatus.PAID)
                .client(user)
                .build();
        Order order2 = Order.builder()
                .id(null)
                .moment(Instant.parse("2019-07-21T03:42:10Z"))
                .orderStatus(OrderStatus.WAITING_PAYMENT)
                .client(user2)
                .build();
        Order order3 = Order.builder()
                .id(null)
                .moment(Instant.parse("2019-07-22T15:21:22Z"))
                .orderStatus(OrderStatus.WAITING_PAYMENT)
                .client(user)
                .build();
        Category category = Category.builder()
                .id(null)
                .name("Electronics")
                .build();
        Category category2 = Category.builder()
                .id(null)
                .name("Books")
                .build();
        Category category3 = Category.builder()
                .id(null)
                .name("Computers")
                .build();
        userRepository.saveAll(Arrays.asList(user, user2));//Returns an unmodifiable list containing two elements.
        orderRepository.saveAll(Arrays.asList(order, order2, order3));
        categoryRepository.saveAll(Arrays.asList(category, category2, category3));
    }
}
