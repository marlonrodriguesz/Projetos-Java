package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import javax.swing.JOptionPane;
import java.util.Scanner;

public class C04EX04 {
    public static void main(String[] args) {
        String nome, nomeMeio, sobreNome;
        int idade;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe seu nome");
        nome = teclado.nextLine();
        System.out.println("Informe seu nomeMeio");
        nomeMeio = teclado.nextLine();
        System.out.println("Informe seu sobrenome");
        sobreNome = teclado.nextLine();
        System.out.println("Informe sua idade");
        idade = teclado.nextInt();
        JOptionPane.showMessageDialog(null,
                sobreNome+", "+nome+" "+nomeMeio+"\nIdade: "+idade+" "+"anos",
                "Aula de java",
        JOptionPane.INFORMATION_MESSAGE);
                teclado.close();
    }
}

