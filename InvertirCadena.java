import javax.swing.JOptionPane;

public class InvertirCadena 
{
    public static void main(String[] args) 
    {
      String texto = JOptionPane.showInputDialog("Ingrese un texto:");
      String invertido = "";

        for (int i = texto.length() - 1; i >= 0; i--) 
            
            {
              invertido += texto.charAt(i);
            }

        JOptionPane.showMessageDialog(null, "Texto invertido: " + invertido);
    }
}
