package ru.yandex.practicum.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FragileParcelTest {

    private FragileParcel parcel;

    @BeforeEach
    void setUp() {
        parcel = new FragileParcel("Ваза", 3, "СПб", 1);
    }

    @Test
    void testCalculateDeliveryCost_RegularWeight() {
        Assertions.assertEquals(12, parcel.calculateDeliveryCost());
    }

    @Test
    void testCalculateDeliveryCost_MinimalWeight() {
        FragileParcel minimal = new FragileParcel("Бокал", 0.5, "СПб", 1);
        Assertions.assertEquals(2, minimal.calculateDeliveryCost());
    }
}