import javax.swing.*;

public class Calculadora 
{
public static void main(String[] args)
{
 String Operacion = JOptionPane.showInputDialog("Ingrese la operacion que desea realizar (sumar, restar, multiplicar, dividir)");
 double Numero1 = Double.parseDouble(JOptionPane.showInputDialog( "Ingrese el primer numero"));
 double Numero2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el segundo numero")); 
 double Resultado = 0;

switch (Operacion) 
{
    case "sumar":
         Resultado = Numero1 + Numero2;
         JOptionPane.showMessageDialog(null, "El resultado de la suma es: "+ (int) Resultado);
         break;

    case "restar":
         Resultado = Numero1 - Numero2;
         JOptionPane.showMessageDialog(null, "El resultado de la resta es: "+ (int) Resultado);
         break;
         
    case "multiplicar":
         Resultado = Numero1 * Numero2;
         JOptionPane.showMessageDialog(null, "El resultado de la multiplicación es: "+ (int) Resultado);
         break;

    case "dividir":
        if (Numero2 != 0) 
            {Resultado = Numero1 / Numero2;}

        else {
            JOptionPane.showMessageDialog(null, "No se puede dividir entre 0");
            return;
             }

         JOptionPane.showMessageDialog(null, "El resultado de la división es: "+ Resultado);
         break;
    
    default:
         JOptionPane.showMessageDialog(null, "La operación no es valida");
    
}
 }
  }
