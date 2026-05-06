package ru.yandex.practicum.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PerishableParcelTest {

    private PerishableParcel parcel;

    @BeforeEach
    void setUp() {
        parcel = new PerishableParcel("Торт", 2, "Казань", 1, 3);
    }

    @Test
    void testCalculateDeliveryCost() {
        Assertions.assertEquals(6, parcel.calculateDeliveryCost());
    }

    @Test
    void testIsExpired_NotExpired() {
        Assertions.assertFalse(parcel.isExpired(3));
    }

    @Test
    void testIsExpired_Expired() {
        Assertions.assertTrue(parcel.isExpired(5));
    }

    @Test
    void testIsExpired_ExactlyOnLastDay() {
        Assertions.assertFalse(parcel.isExpired(4));
    }
}