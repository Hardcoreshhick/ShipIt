package ru.yandex.practicum.model;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private final List<T> parcels = new ArrayList<>();
    private final int maxWeight;
    private int currentWeight = 0;

    public ParcelBox(int maxWeight) {
        if (maxWeight <= 0) {
            System.out.println("Ошибка: максимальный вес коробки должен быть больше 0. Установлено значение 1");
            this.maxWeight = 1;
        } else {
            this.maxWeight = maxWeight;
        }
    }

    public void addParcel(T parcel) {
        if (parcel == null) {
            System.out.println("Ошибка: посылка не может быть null");
            return;
        }
        if (currentWeight + parcel.weight <= maxWeight) {
            parcels.add(parcel);
            currentWeight += (int) parcel.weight;
            System.out.println("Посылка \"" + parcel.getDescription() + "\" добавлена в коробку");
        } else {
            System.out.println(" Превышен максимальный вес коробки. Посылка \"" + parcel.getDescription() +
                    "\" не добавлена");
        }
    }

    public List<T> getAllParcels() {
        return new ArrayList<>(parcels);
    }

    public int getCurrentWeight() {
        return currentWeight;
    }
}


