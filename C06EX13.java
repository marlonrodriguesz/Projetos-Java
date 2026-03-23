package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX13 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int horasInicio, minutosInicio, horasFim,
                minutosFim, duracao, inicio, fim,horas, minutos;
        System.out.print("Qual hora o jogo começou: ");
        horasInicio = teclado.nextInt();
        System.out.print("Qual minuto o jogo começou: ");
        minutosInicio = teclado.nextInt();
        System.out.print("Qual hora o jogo terminou: ");
        horasFim = teclado.nextInt();
        System.out.print("Qual minuto o jogo terminou: ");
        minutosFim = teclado.nextInt();
        inicio = horasInicio * 60 + minutosInicio;
        fim = horasFim * 60 + minutosFim;

        duracao = fim - inicio;
        horas = duracao/60;
        minutos = duracao%60;
        System.out.print(horas+" hs e "+minutos+" minutos");

    }
}
