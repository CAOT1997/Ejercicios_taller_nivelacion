import javax.swing.JOptionPane;

public class ContadorVocalesyConsonantes 
{
    public static void main(String[] args) 
    {
        String palabra = JOptionPane.showInputDialog( "Ingrese una palabra");
        int consonantes = 0;
        int vocales = 0;
        for (int i = 0; i < palabra.length(); i++)
        {
            char letra = palabra.charAt(i);

            if (letra == 'a' || letra == 'e'|| letra =='i' || letra =='o' || letra =='u' ||letra == 'A' || letra == 'E'|| letra =='I' || letra =='O' || letra =='U') 
                { vocales++;}

            else if (letra >= 'a' && letra <='z' || letra >= 'A' && letra <='Z') 
                {consonantes++;}
        }
        JOptionPane.showMessageDialog(null, "Vocales:" +vocales + " / Consonantes: " + consonantes);
    }
}
