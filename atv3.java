package atividadeLista1;

import java.util.concurrent.ThreadLocalRandom;

public class atv3 implements Runnable{
    int A, B, X; // A = valor minimo, B = valor máximo e X = quantia de número aleatório.

    public atv3(Integer A, Integer B, Integer X){
        this.A = A;
        this.B = B;
        this.X = X;
    }

    public void run(){
        int numAleatório;
        for (int i=0; i < X; i++){
            // Definindo o máximo e minimo que pode gerar. (Botar sempre +1 ao máximo se quiser que chegue até o número desejado, pois se for de 1-10, o maior número vai ser 9)
            numAleatório = ThreadLocalRandom.current().nextInt(A, (B+1));
            System.out.println("Número aleatorio entre " + A + " e " + B + ": " + numAleatório);
        }
    }
}
