package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
import javax.swing.JOptionPane;
public class C04EX05 {
    public static void main(String[] args) {
        String nome, CPF, identidade, titulodeEleitor, carteiradeMotorista, nomedaEmpresa;
        double salario;
        Scanner arquivo = new Scanner(
        C04EX05.class.getResourceAsStream("marlon.txt"));

        nome = arquivo.nextLine();

        CPF = arquivo.nextLine();

        identidade = arquivo.nextLine();

        titulodeEleitor = arquivo.nextLine();

        carteiradeMotorista = arquivo.nextLine();

        nomedaEmpresa = arquivo.nextLine();

        salario = arquivo.nextDouble();
        JOptionPane.showMessageDialog(null,
                "FICHA DE FUNCIONAL DE: " + nome + "\n" + "CPF:.......................... " + CPF + "\nIDENTIDADE:....................... " + identidade + "\nTitulo de eleitor:................................. " + titulodeEleitor + "\nCarteira de motorista:............................. " + carteiradeMotorista + "\nNome da empresa:............................... " + nomedaEmpresa + "\nSalario:......................................" +
                        "" +
                        " " + salario,
                "aula de java",
                JOptionPane.INFORMATION_MESSAGE);
        arquivo.close();
    }
}
