package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import javax.swing.JOptionPane;
public class C06EX05 {
    public static void main(String[] args) {
        int numero;
        String resultado;

        resultado = JOptionPane.showInputDialog(null,"Digite um número inteiro: ", "Aula de Java",JOptionPane.INFORMATION_MESSAGE);

        numero = Integer.parseInt(resultado);


        if (numero % 5 == 0 || numero  % 7 == 0) {
            resultado = ": O número " + numero + " é divisível por 5 e 7 ao mesmo tempo";
        }
        else {
                resultado = ": O Número " + numero + " não é divisível por 5 e 7 ao mesmo tempo";
        }
                JOptionPane.showMessageDialog(null, "Resultado"+resultado,"\n Aula de java",JOptionPane.INFORMATION_MESSAGE);
        }
    }

