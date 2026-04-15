package Despues;

import java.util.List;

public class InvoicePrinter {
    public String printInvoice(String customerName, List<Double> itemPrices, boolean premium) {
        double subtotal = getSubtotal(itemPrices);

        double discount = descuento();
        discount = obtenerDescuento(premium, subtotal, discount);

        double taxed = tasas(subtotal, discount);

        return imprimir(customerName, itemPrices, subtotal, discount, taxed);
    }

    private static double descuento() {
        double discount = 0;
        return discount;
    }

    private static double tasas(double subtotal, double discount) {
        double taxed = (subtotal - discount) * 1.21;
        return taxed;
    }

    private static String imprimir(String customerName, List<Double> itemPrices, double subtotal, double discount, double taxed) {
        StringBuilder sb = new StringBuilder();
        sb.append("CUSTOMER: ").append(customerName).append("\n");
        sb.append("ITEMS: ").append(itemPrices.size()).append("\n");
        sb.append("SUBTOTAL: ").append(String.format("%.2f", subtotal)).append("\n");
        sb.append("DISCOUNT: ").append(String.format("%.2f", discount)).append("\n");
        sb.append("TOTAL(IVA 21%): ").append(String.format("%.2f", taxed)).append("\n");

        return sb.toString();
    }

    private static double obtenerDescuento(boolean premium, double subtotal, double discount) {
        if (premium) {
            if (subtotal >= 200) discount = subtotal * 0.15;
            else if (subtotal >= 100) discount = subtotal * 0.10;
            else discount = subtotal * 0.05;
        }
        return discount;
    }

    private static double getSubtotal(List<Double> itemPrices) {
        double subtotal = 0;
        for (Double p : itemPrices) {
            if (p != null) subtotal += p;
        }
        return subtotal;
    }

}
