package main;

import javax.swing.*;

public class ValidarFechas {
    public static void main(String[] args) {
        int DiasMes = 0;

        int dia = Integer.parseInt(JOptionPane.showInputDialog("Ingresa el dia: "));

        int mes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes(numero): "));

        if(mes < 1 || mes > 12)
        {
            JOptionPane.showMessageDialog(null,"Ingrese un mes valido.");
            System.exit(0);
        }

        int year = Integer.parseInt(JOptionPane.showInputDialog("Ingresa el año: "));

        if(year < 1 || year > 3200)
        {
            JOptionPane.showMessageDialog(null,"Ingrese un año valido.");
            System.exit(0);
        }


        if(mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12)
        {
            DiasMes = 31;
        }

        else if(mes == 4 || mes  == 6 || mes == 9 || mes == 11)
        {
            DiasMes = 30;
        }
        else if(mes == 2)
        {
            boolean bisiesto = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            if (bisiesto)
            {
                DiasMes = 29;
            }
            else
            {
                DiasMes = 28;
            }
        }

        if(dia < 1 || dia > DiasMes)
        {
            JOptionPane.showMessageDialog(null,"Ingrese un día válido.");
        }

        else
        {
            JOptionPane.showMessageDialog(null,"La fecha "+dia+"/"+mes+"/"+year+" es válida.");
        }

    }
}
