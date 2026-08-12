package atividadeLista1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class atv10 {

    public static void main(String[] args) {
        int quantidadePacientes = 10;

        // Cria um pool com exatamente 2 threads
        ExecutorService prontoSocorro = Executors.newFixedThreadPool(2);

        System.out.println("Pronto Socorro aberto. Quantia de pacientes para atender: " + quantidadePacientes + "\n");

        for (int i = 1; i <= quantidadePacientes; i++) {
            // Cada paciente é uma tarefa que será entregue aos médicos
            Runnable paciente = new Atendimento("Paciente " + i);
            prontoSocorro.execute(paciente);
        }

        // Informa que não serão aceitos novos pacientes na fila
        prontoSocorro.shutdown();

        try {
            // Aguarda até que todos os atendimentos sejam finalizados
            prontoSocorro.awaitTermination(1, TimeUnit.HOURS);
            System.out.println("\nTodos os pacientes foram atendidos. Pronto Socorro fechado.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

// Classe que define o fluxo de cada atendimento
class Atendimento implements Runnable {
    private final String nomePaciente;

    public Atendimento(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    @Override
    public void run() {
        // Captura o nome da thread atual para identificar qual médico está atendendo.
        // O pool gera nomes como "pool-1-thread-1" e "pool-1-thread-2".
        String nomeMedico = Thread.currentThread().getName()
                .replace("pool-1-thread-", "Médico ");

        System.out.println(nomeMedico + " Iniciou o atendimento de " + nomePaciente);

        try {
            // Gera um tempo de atendimento randômico entre 1 a 5 segundos
            int tempoAtendimento = ThreadLocalRandom.current().nextInt(1000, 5001);

            // Simula o tempo que o médico passa com o paciente bloqueando a thread atual
            Thread.sleep(tempoAtendimento);

            System.out.println(nomeMedico + " Finalizado o atendimento de " + nomePaciente +
                    " (Duração: " + (tempoAtendimento / 1000.0) + "s)");
        } catch (InterruptedException e) {
            System.out.println("O atendimento de " + nomePaciente + " foi interrompido.");
        }
    }
}