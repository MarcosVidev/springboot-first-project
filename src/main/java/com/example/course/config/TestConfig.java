package com.example.course.config;

import com.example.course.entities.Category;
import com.example.course.entities.Order;
import com.example.course.entities.Product;
import com.example.course.entities.User;
import com.example.course.entities.enums.OrderStatus;
import com.example.course.repositories.CategoryRepository;
import com.example.course.repositories.OrderRepository;
import com.example.course.repositories.ProductRepository;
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
    private final ProductRepository productRepository;

    public TestConfig(UserRepository userRepository, OrderRepository orderRepository, CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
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
        Product product = Product.builder()
                .id(null)
                .name("Televisão")
                .description("22'")
                .price(2000.0)
                .imgURL("")
                .build();
        Product product1 = Product.builder()
                .id(null)
                .name("Smart TV")
                .description("Nulla eu imperdiet purus. Maecenas ante.")
                .price(2190.0)
                .imgURL("")
                .build();
        Product product2 = Product.builder()
                .id(null)
                .name("Macbook Pro")
                .description("Nam eleifend maximus tortor, at mollis.")
                .price(1250.0)
                .imgURL("")
                .build();
        Product product3 = Product.builder()
                .id(null)
                .name("PC Gamer")
                .description("Donec aliquet odio ac rhoncus cursus.")
                .price(1200.0)
                .imgURL("")
                .build();
        Product product4 = Product.builder()
                .id(null)
                .name("Rails for Dummies")
                .description("Cras fringilla convallis sem vel faucibus.")
                .price(100.99)
                .imgURL("")
                .build();
        userRepository.saveAll(Arrays.asList(user, user2));//Returns an unmodifiable list containing two elements.
        orderRepository.saveAll(Arrays.asList(order, order2, order3));
        categoryRepository.saveAll(Arrays.asList(category, category2, category3));
        productRepository.saveAll(Arrays.asList(product, product1, product2, product3, product4));
    }
}
