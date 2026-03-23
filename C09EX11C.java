package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

public class C09EX11C {
    public static void main(String[] args) {
        int n = 3, raiz = 5;
        double serie = 0, num, den;
        for (int aux = 1; aux <= 100; aux++){
            num = n * Math.sqrt(raiz);
            den = Math.pow(5, aux);
            n += 2;
            raiz += 4;
            serie += num / den;
        }
        serie = Math.pow(serie,2);
        System.out.println(serie);
    }
}
