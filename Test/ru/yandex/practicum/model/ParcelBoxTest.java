package ru.yandex.practicum.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ParcelBoxTest {

    private ParcelBox<StandardParcel> box;
    private StandardParcel lightParcel;
    private StandardParcel heavyParcel;
    private StandardParcel exactParcel;

    @BeforeEach
    void setUp() {
        box = new ParcelBox<>(50);
        lightParcel = new StandardParcel("Книга", 30, "Москва", 1);
        heavyParcel = new StandardParcel("Энциклопедия", 60, "Москва", 1);
        exactParcel = new StandardParcel("Точно 50", 50, "Москва", 1);
    }

    @Test
    void testAddParcel_WithinLimit_ShouldAdd() {
        box.addParcel(lightParcel);

        Assertions.assertEquals(1, box.getAllParcels().size());
        Assertions.assertEquals(30, box.getCurrentWeight());
    }

    @Test
    void testAddParcel_ExceedsLimit_ShouldNotAdd() {
        box.addParcel(heavyParcel);

        Assertions.assertEquals(0, box.getAllParcels().size());
        Assertions.assertEquals(0, box.getCurrentWeight());
    }

    @Test
    void testAddParcel_ExactlyAtLimit_ShouldAdd() {
        box.addParcel(exactParcel);

        Assertions.assertEquals(1, box.getAllParcels().size());
        Assertions.assertEquals(50, box.getCurrentWeight());
    }

    @Test
    void testAddParcel_SecondParcelExceedsLimit_ShouldNotAddSecond() {
        box.addParcel(lightParcel);
        StandardParcel second = new StandardParcel("Словарь", 30, "Москва", 1);
        box.addParcel(second);

        Assertions.assertEquals(1, box.getAllParcels().size());
        Assertions.assertEquals(30, box.getCurrentWeight());
    }
}