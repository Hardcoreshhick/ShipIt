package ru.yandex.practicum.model;

public class StandardParcel extends Parcel {
    private static final int BASE_COST = 2;

    public StandardParcel(String description, double weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public int calculateDeliveryCost() {
        return (int) (weight * BASE_COST);
    }
}
