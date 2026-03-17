package main;

import javax.swing.*;

public class PatronEstrategia {
    public static void main(String[] args) {
        int years = Integer.parseInt(JOptionPane.showInputDialog("Años siendo cliente: "));
        int descuento = switch (years)
        {
            case 1 -> 5;
            case 2 -> 10;
            case 3 -> 15;
            case 4 -> 20;
            case 5 -> 25;
            default -> 0;
        };

        double precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio del prodcuto: "));
        while(precio <= 0)
        {
            JOptionPane.showMessageDialog(null,"Ingrese un precio mayor a 0.");
            precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio del prodcuto: "));
        }
        double total_descuento = precio * (descuento/100.0);
        double total_pagar = precio - total_descuento;
        JOptionPane.showMessageDialog(null,"Años siendo cliente: " + years +
                "\nDescuento: " + descuento + "%" +
                "\nPrecio: " + precio +
                "\nTotal a pagar: " + total_pagar);
    }
}
