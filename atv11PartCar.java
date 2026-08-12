package atividadeLista1;
import java.util.concurrent.ThreadLocalRandom;

public class atv11PartCar implements Runnable {
    private final String nomeParte;

    public atv11PartCar(String nomeParte) {
        this.nomeParte = nomeParte;
    }

    @Override
    public void run() {
        try {
            // Gera um tempo aleatório entre 1 e 4 segundos para construir a parte
            int tempoConstrucao = ThreadLocalRandom.current().nextInt(1000, 4001);
            Thread.sleep(tempoConstrucao);

            // Informa no console que a thread finalizou sua tarefa específica
            System.out.println("A peça '" + nomeParte + "' foi finalizada.");
        } catch (InterruptedException e) {
            System.out.println("A construção de '" + nomeParte + "' foi interrompida.");
        }
    }
}