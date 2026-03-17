package main;

import javax.swing.*;

public class MejoraSwitch {
    /*Mejora de sentencia switch*/

    public static void main(String[] args) {
        // switch tradicional que asigna un valor a una variable en una Switch Expression que devuelva el valor directamente
        int dia = 2;
        String NombreDia = switch (dia)
        {
            case 1 -> "Lunes";
            case 2 -> "Martes";
            case 3 -> "Miércoles";
            case 4 -> "Jueves";
            case 5 -> "Viernes";
            default -> "Desconocido";

        };
        JOptionPane.showMessageDialog(null,NombreDia);
    /*
    Forma usual de usar la sentencia swtich
        switch (dia)
        {
            case 1:
                NombreDia = "Lunes";
                break;
            case 2:
                NombreDia = "Martes";
                break;
            case 3:
                NombreDia = "Miércoles";
                break;
            case 4:
                NombreDia = "Viernes";
                break;
            default:
                nombreDia = "Desconocido";
        }
        */



    }
}
