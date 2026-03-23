package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int tempo, hora, minutos, segundos;
        System.out.print("Informe o tempo do evento em segundos: ");
        tempo = teclado.nextInt();
        hora = tempo / 3600;
        minutos = tempo % 3600 / 60;
        segundos = tempo %60;

        System.out.println("Hora: "+hora);
        System.out.println("Minutos: "+minutos);
        System.out.println("Segundos: "+segundos);
        teclado.close();
    }
}

