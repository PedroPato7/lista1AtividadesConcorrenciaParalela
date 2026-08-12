package atividadeLista1;

public class atv9Impar implements Runnable{
    private atv9Par.Gerador gerador;
    private int quant;

    public atv9Impar(atv9Par.Gerador gerador, int quant) {
        this.gerador = gerador;
        this.quant = quant;
    }

    @Override
    public void run() {
        int numero = 1;
        for (int i = 0; i < quant; i++) {
            gerador.gerarImpar(numero);
            numero += 2;
        }
        gerador.avisarFimImpar();
    }
}
