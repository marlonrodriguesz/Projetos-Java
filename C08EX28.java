package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues


public class C08EX28 {
    public static void main(String[] args) {
        int soma = 0, contador = 0;
        for (int num = 1; num <= 1000; num++){
            for(int aux = 1; aux <= num; aux++){
                if(num == aux * (aux+1) * (aux+2)){
                 contador++;
                 soma+=num;
                    System.out.println(num);
                }
            }

        }
        System.out.println();
        int media = soma / contador;
        System.out.println("Média: "+media);
    }
}
