package Despues;

public class ShippingCost {

    private static final double BASE = 4.99;
    private static final int WEIGHT = 20;
    private static final int DISTANCE = 500;
    private static final int SUPERIOR_WEIGHT = 10;
    private static final double SUPERIOR_DISTANCE = 7.5;
    private static final double TASA = 0.02;

    public double calculate(double weightKg, double distanceKm) {
        double base = BASE;
        if (weightKg > WEIGHT) base += SUPERIOR_WEIGHT;
        if (distanceKm > DISTANCE) base += SUPERIOR_DISTANCE;
        return base + distanceKm * TASA;
    }
}
