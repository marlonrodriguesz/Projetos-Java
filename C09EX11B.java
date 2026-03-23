package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

public class C09EX11B {
    public static void main(String[] args) {
        double serie = 0, num, den;
        int raiz = 7;
        for (int aux = 1; aux <= 100; aux++){
            num = aux * 3- 2;
            den = Math.sqrt(raiz);
            raiz += 3;
            serie += num/den;
        }
        serie = (5.0 /3.0) * serie;
        System.out.println(serie);
    }
}
