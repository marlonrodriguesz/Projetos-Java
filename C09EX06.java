package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

public class C09EX06 {
    public static void main(String[] args) {
        int rep = 20;
        double serieM = 0, num, den, serie;
        for (int aux = 1; aux <= rep; aux++){

            num = aux;
            den = Math.sqrt(aux + 2);

            serieM += 10 + num / den;

        }

        System.out.println(serieM);
    }
}
