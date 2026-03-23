package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX05 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int contFu = 0, contCi = 0, contBel = 0, candidato;

        for (int i = 1; i <= 3; i++) {
            System.out.print("INFORME SEU CANDITADO UTILIZANDO 1- BELTRANO, 2- CICLANO, 3- BELTRANO: ");
            candidato = teclado.nextInt();
            if (candidato == 1) {
                contFu++;
            }
            if(candidato == 2) {
                contCi++;
            }
            if (candidato == 3) {
                contBel++;
            }
        }
        if (contFu > contCi && contFu > contBel){
            System.out.println("ELEITO FULANO");
        } else if (contCi > contBel){
            System.out.println("ELEITO CICLANO");
        } else {
            System.out.println("ELEITO BELTRANO");
        }
    }
}
