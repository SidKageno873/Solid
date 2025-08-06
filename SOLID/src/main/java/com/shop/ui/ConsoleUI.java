package com.shop.ui;

import com.shop.model.Order;
import com.shop.service.CartService;
import com.shop.service.ShopService;

import java.util.Scanner;

public class ConsoleUI {
    private final ShopService shopService;
    private final CartService cartService;
    private final Scanner scanner;

    public ConsoleUI() {
        this.shopService = new ShopService();
        this.cartService = new CartService(shopService);
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Добро пожаловать в магазин!");

        while (true) {
            printMainMenu();
            int choice = readIntInput();

            switch (choice) {
                case 1:
                    showProducts();
                    break;
                case 2:
                    showCart();
                    break;
                case 3:
                    checkout();
                    break;
                case 4:
                    System.out.println("До свидания!");
                    return;
                default:
                    System.out.println("Неверный выбор, попробуйте снова");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\nГлавное меню:");
        System.out.println("1. Просмотреть товары");
        System.out.println("2. Посмотреть корзину");
        System.out.println("3. Оформить заказ");
        System.out.println("4. Выход");
        System.out.print("Выберите пункт: ");
    }

    private void showProducts() {
        System.out.println("\nДоступные товары:");
        shopService.getAllProducts().forEach(p ->
                System.out.println(p.getId() + ". " + p)
        );

        System.out.println("\n1. Добавить товар в корзину");
        System.out.println("2. Вернуться в главное меню");
        System.out.print("Выберите действие: ");

        int choice = readIntInput();
        if (choice == 1) {
            System.out.print("Введите ID товара: ");
            String productId = scanner.nextLine();
            cartService.addToCart(productId);
            System.out.println("Товар добавлен в корзину");
        }
    }

    private void showCart() {
        System.out.println("\nВаша корзина:");
        cartService.getCart().getItems().forEach(System.out::println);
        System.out.printf("Итого: $%.2f\n", cartService.getCart().getTotal());

        System.out.println("\n1. Удалить товар из корзины");
        System.out.println("2. Вернуться в главное меню");
        System.out.print("Выберите действие: ");

        int choice = readIntInput();
        if (choice == 1) {
            System.out.print("Введите ID товара для удаления: ");
            String productId = scanner.nextLine();
            cartService.removeFromCart(productId);
            System.out.println("Товар удален из корзины");
        }
    }

    private void checkout() {
        Order order = cartService.checkout();
        if (order == null) {
            System.out.println("Корзина пуста!");
            return;
        }

        System.out.println("\nЗаказ успешно оформлен!");
        System.out.println(order);
        System.out.println("Состав заказа:");
        order.getItems().forEach(System.out::println);
    }

    private int readIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Неверный ввод. Пожалуйста, введите число: ");
            }
        }
    }
}