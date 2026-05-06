package ru.yandex.practicum.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StandardParcelTest {

    private StandardParcel parcel;

    @BeforeEach
    void setUp() {
        parcel = new StandardParcel("Книга", 5, "Москва", 1);
    }

    @Test
    void testCalculateDeliveryCost_RegularWeight() {
        Assertions.assertEquals(10, parcel.calculateDeliveryCost());
    }

    @Test
    void testCalculateDeliveryCost_ZeroWeight() {
        StandardParcel zero = new StandardParcel("Пусто", 0, "Москва", 1);
        Assertions.assertEquals(0, zero.calculateDeliveryCost());
    }
}