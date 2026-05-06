package ru.yandex.practicum.app;


import ru.yandex.practicum.model.*;
import ru.yandex.practicum.tracking.Trackable;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackableItems = new ArrayList<>();

    // Коробки для каждого типа посылок
    private static final ParcelBox<StandardParcel> standardBox = new ParcelBox<>(100);
    private static final ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(100);
    private static final ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(100);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    showBoxContent();
                    break;
                case 5:
                    updateTrackableStatus();
                    break;
                case 0:
                    System.out.println("До свидания!");
                    running = false;
                    break;
                default:
                    System.out.println("Такого пункта нет. Выберите 1-5, для выхода 0");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\nВыберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Показать содержимое коробки");
        System.out.println("5 — Обновить статус трекинга (хрупкие)");
        System.out.println("0 — Завершить");
    }

    private static void addParcel() {
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Хрупкая");
        System.out.println("3 — Скоропортящаяся");
        int type = Integer.parseInt(scanner.nextLine());

        if (type < 1 || type > 3) {
            System.out.println(" Такого пункта нету. Выберите 1 - Стандартная , 2 - Хрупкая,  3 - Скоропортящаяся.");
            return;
        }

        System.out.print("Введите описание: ");
        String description = scanner.nextLine();

        if (description.isEmpty()) {
            System.out.println("Ошибка: описание не может быть пустым");
            return;
        }

        System.out.print("Введите вес: ");
        double weight = Double.parseDouble(scanner.nextLine());

        if (weight <= 0) {
            System.out.println("Ошибка: вес должен быть больше 0");
            return;
        }

        System.out.print("Введите адрес доставки: ");
        String address = scanner.nextLine();

        if (address.isEmpty()) {
            System.out.println("Ошибка: адрес доставки не может быть пустым");
            return;
        }

        System.out.print("Введите день отправки: ");
        int sendDay = Integer.parseInt(scanner.nextLine());

        if (sendDay < 1 || sendDay > 31) {
            System.out.println("Ошибка: день отправки должен быть от 1 до 31");
            return;
        }

        switch (type) {
            case 1:
                StandardParcel sp = new StandardParcel(description, weight, address, sendDay);
                allParcels.add(sp);
                standardBox.addParcel(sp);
                System.out.println("Стандартная посылка добавлена");
                break;
            case 2:
                FragileParcel fp = new FragileParcel(description, weight, address, sendDay);
                allParcels.add(fp);
                trackableItems.add(fp);
                fragileBox.addParcel(fp);
                System.out.println("Хрупкая посылка добавлена");
                break;
            case 3:
                System.out.print("Введите срок хранения (дней): ");
                int storageDay = Integer.parseInt(scanner.nextLine());

                if (storageDay <= 0) {
                    System.out.println("Ошибка: срок хранения должен быть больше 0");
                    return;
                }

                PerishableParcel pp = new PerishableParcel(description, weight, address, sendDay, storageDay);
                allParcels.add(pp);
                perishableBox.addParcel(pp);
                System.out.println("Скоропортящаяся посылка добавлена");
                break;
            default:
                System.out.println("Такого пункта нету. Выберите от 1 до 3");
        }
    }

    private static void sendParcels() {
        if (allParcels.isEmpty()) {
            System.out.println("Нет посылок для отправки");
            return;
        }
        for (Parcel p : allParcels) {
            p.packageItem();
            p.deliver();
            System.out.println();
        }
    }

    private static void calculateCosts() {
        if (allParcels.isEmpty()) {
            System.out.println("Нет посылок для расчёта");
            return;
        }
        int total = 0;
        for (Parcel p : allParcels) {
            total += p.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки: " + total);
    }

    private static void showBoxContent() {
        System.out.println("Выберите тип коробки:");
        System.out.println("1 — Стандартные");
        System.out.println("2 — Хрупкие");
        System.out.println("3 — Скоропортящиеся");
        int type = Integer.parseInt(scanner.nextLine());

        List<? extends Parcel> parcels;
        switch (type) {
            case 1:
                parcels = standardBox.getAllParcels();
                break;
            case 2:
                parcels = fragileBox.getAllParcels();
                break;
            case 3:
                parcels = perishableBox.getAllParcels();
                break;
            default:
                System.out.println("Неверный выбор");
                return;
        }

        if (parcels.isEmpty()) {
            System.out.println("Коробка пуста");
        } else {
            System.out.println("Содержимое коробки:");
            for (Parcel p : parcels) {
                System.out.println(" - " + p.getDescription());
            }
        }
    }

    private static void updateTrackableStatus() {
        if (trackableItems.isEmpty()) {
            System.out.println("Нет отслеживаемых посылок");
            return;
        }
        System.out.print("Введите новое местоположение: ");
        String location = scanner.nextLine();
        for (Trackable t : trackableItems) {
            t.reportStatus(location);
        }
    }
}
