package main;

import javax.swing.*;

public class ValidacionContra {
    public static void main(String[] args) {
        String contra;
        do {
            JOptionPane.showMessageDialog(null,"Ingrese una contrasña que contenga al menos 8 caracteres, una letra mayúscula y un número.");
            contra = JOptionPane.showInputDialog("Ingrese una contraseña segura: ");
            if(contra.length() < 8 )
            {
                JOptionPane.showMessageDialog(null,"Contraseña insegura.");
                continue;
            }


            boolean tiene_mayus = false;
            boolean tiene_numero = false;

            for(int i = 0; i < contra.length(); i++)
            {
                char c = contra.charAt(i);

                if(Character.isUpperCase(c))
                {
                    tiene_mayus = true;
                }

                if(Character.isDigit(c))
                {
                    tiene_numero = true;
                }
            }

            if(tiene_mayus && tiene_numero)
            {
                JOptionPane.showMessageDialog(null,"Contraseña Segura");
            }
            else
            {
                JOptionPane.showMessageDialog(null,"La contraseña debe de contener al menos una letra en mayúsula y un número.");
                continue;
            }
        }while (contra.length() < 8);
    }
}
