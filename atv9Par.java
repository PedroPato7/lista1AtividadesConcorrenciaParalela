package atividadeLista1;

public class atv9Par implements Runnable {

    public Gerador gerador;
    private int quant;

    public atv9Par(Gerador gerador, int quant) {
        this.gerador = gerador;
        this.quant = quant;
    }
    @Override
    public void run() {
        int num = 0;
        for (int i = 0; i < quant ;i++){
            gerador.gerarPar(num);
            num += 2;
        }
        gerador.avisarFimPar();
    }

    public static class Gerador {
        boolean vezPar = true;
        boolean parEnd = false;
        boolean imparEnd = false;

        public synchronized void gerarPar(int num) {
            try {
                // Espera até a thread do impar terminar.
                while (!vezPar && !imparEnd) {
                    wait();
                }
                System.out.println("Thread Par gerou: " + num);
                vezPar = false; //Passa a vez pra Thread Impar
                notifyAll(); // Acorda a Thread Impar
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        public synchronized void gerarImpar(int num) {
            try {
                while (vezPar && !parEnd) {
                    wait();
                }
                System.out.println("Thread Impar gerou: " + num);
                vezPar = true;
                notifyAll();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        // Métodos para avisar que a Thread terminou seu trabalho
        public synchronized void avisarFimPar() {
            parEnd = true;
            notifyAll(); // Acorda a ímpar caso ela esteja esperando
        }

        public synchronized void avisarFimImpar() {
            imparEnd = true;
            notifyAll(); // Acorda a par caso ela esteja esperando
        }
    }
}
