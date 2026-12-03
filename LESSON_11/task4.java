package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PriceCalculatorTest {

    private final PriceCalculator priceCalculator = new PriceCalculator();

    @Test
    public void shouldBeNegativeWhenBikeAndDistanceIs0Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.BIKE, 0);
        Assertions.assertTrue(price < 0);
    }

    @Test
    public void shouldReturn100ForBikeAndDistanceIs10Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.BIKE, 10);
        Assertions.assertEquals(Integer.valueOf(100), price);
    }

    @Test
    public void shouldBeNegativeWhenBikeAndDistanceIs21Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.BIKE, 21);
        Assertions.assertTrue(price < 0);
    }

    @Test
    public void shouldBeNegativeWhenCarAndDistanceIs0Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.CAR, 0);
        Assertions.assertTrue(price < 0);
    }

    @Test
    public void shouldBeNegativeWhenCarAndDistanceIs1001Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.CAR, 1001);
        Assertions.assertTrue(price < 0);
    }

    @Test
    public void shouldReturn7000ForCarAndDistanceIs1000Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.CAR, 1000);
        Assertions.assertEquals(Integer.valueOf(7000), price);
    }

    @Test
    public void shouldBeNegativeWhenTruckAndDistanceIs0Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.TRUCK, 0);
        Assertions.assertTrue(price < 0);
    }

    @Test
    public void shouldReturn5000ForTruckAndDistanceIs1000Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.TRUCK, 1000);
        Assertions.assertEquals(Integer.valueOf(5000), price);
    }

    @Test
    public void shouldBeNullWhenDroneAndDistanceIs0Km() {
        Integer price = priceCalculator.calculatePrice(TransportType.DRONE, 0);
        Assertions.assertNull(price);
    }
}

class PriceCalculator {

    private static final int BIKE_PRICE_PER_KM = 10;
    private static final int CAR_PRICE_PER_KM = 7;
    private static final int TRUCK_PRICE_PER_KM = 5;

    public Integer calculatePrice(TransportType transportType, int distanceKm) {
        switch (transportType) {
            case BIKE:
                return calculateForBike(distanceKm);
            case CAR:
                return calculateForCar(distanceKm);
            case TRUCK:
                return calculateForTruck(distanceKm);
            default:
                return null;
        }
    }

    private int calculateForTruck(int distanceKm) {
        if (distanceKm <= 0)
            return -1;
        return distanceKm * TRUCK_PRICE_PER_KM;
    }

    private int calculateForCar(int distanceKm) {
        if (distanceKm > 1000)
            return -2;
        if (distanceKm <= 0)
            return -1;
        return distanceKm * CAR_PRICE_PER_KM;
    }

    private int calculateForBike(int distanceKm) {
        if (distanceKm > 20)
            return -2;
        if (distanceKm <= 0)
            return -1;
        return distanceKm * BIKE_PRICE_PER_KM;
    }
}
enum TransportType {
    BIKE, CAR, TRUCK, DRONE
}