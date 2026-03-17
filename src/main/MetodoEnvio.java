package main;

import javax.swing.*;

public class MetodoEnvio {
    public static void main(String[] args) {
        double peso;
        double distancia;
        do{
            boolean fragil = false;

            peso = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el peso del paquete: "));
            distancia = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la distancia del envío: "));
            String estado = JOptionPane.showInputDialog("El paquete es frágil(SI/NO): ");

            if(estado.equalsIgnoreCase("si"))
            {
                fragil = true;
            }

            if(peso <= 0 || distancia <= 0)
            {
                JOptionPane.showMessageDialog(null,"Ingrese una cantidad  o distancia valida.");
                continue;
            }

            if(peso >= 50 && distancia >= 100)
            {
                JOptionPane.showMessageDialog(null,"TRANSPORTE PESADO");
            }
            else if(peso <= 10 && distancia <= 20)
            {
                JOptionPane.showMessageDialog(null,"USAR DRON");
            }

            else if(peso <= 50 && peso > 10 && fragil)
            {
                JOptionPane.showMessageDialog(null,"ENVÍO PREMIUM");
            }


        }while(peso <= 0 || distancia <= 0);
    }
}
