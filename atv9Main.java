package atividadeLista1;

import atividadeLista1.atv9Impar;
import atividadeLista1.atv9Par;

import java.util.concurrent.ThreadLocalRandom;

public class atv9Main {
    public static void main(String[] args) {
        atv9Par.Gerador gerador = new atv9Par.Gerador();

        // Sorteando quantidades diferentes para cada Thread
        int qtdPares = ThreadLocalRandom.current().nextInt(5, 15);
        int qtdImpares = ThreadLocalRandom.current().nextInt(5, 15);

        while (qtdPares == qtdImpares) { // Garante que não sejam iguais
            qtdImpares = ThreadLocalRandom.current().nextInt(5, 15);
        }

        System.out.println("Quantidade Pares: " + qtdPares + " | Quantidade Ímpares: " + qtdImpares);
        System.out.println("-------------------------------------------------");

        new Thread(new atv9Par(gerador, qtdPares)).start();
        new Thread(new atv9Impar(gerador, qtdImpares)).start();
    }
}