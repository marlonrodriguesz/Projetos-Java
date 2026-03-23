package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

public class C08EX23 {
    public static void main(String[] args) {
        int media;
        int soma = 0, cont = 0;
        for (int num = 1000; num <= 9999; num++){
            int dig1 = num / 1000;
            int dig2 = num / 100 % 10;
            int dig3 = num / 10 % 10;
            int dig4 = num % 10;
            if (dig1 == dig4 && dig2 == dig3){
                System.out.println(num);
                soma += num;
                cont++;
            }
        }
        media = soma / cont;
        System.out.println("Média = "+media);
    }
}
