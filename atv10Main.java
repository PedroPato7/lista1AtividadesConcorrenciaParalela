package atividadeLista1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class atv10Main {
    public static void main(String[] args) {
        int quantidadePacientes = 10; // Você pode alterar este valor

        // Cria um pool com exatamente 2 threads (representando os 2 médicos)
        ExecutorService prontoSocorro = Executors.newFixedThreadPool(2);

        System.out.println("Pronto Socorro aberto. Iniciando triagem de " + quantidadePacientes + " pacientes...\n");

        // Coloca os pacientes na fila de atendimento
        for (int i = 1; i <= quantidadePacientes; i++) {
            Runnable paciente = new Atendimento("Paciente " + i);
            prontoSocorro.execute(paciente);
        }

        // Informa que não serão aceitos novos pacientes
        prontoSocorro.shutdown();

        try {
            // Trava o main até que os 2 médicos terminem de atender todos os pacientes da fila
            prontoSocorro.awaitTermination(1, TimeUnit.HOURS);
            System.out.println("\nTodos os pacientes foram atendidos. Pronto Socorro fechado.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}