package atividadeLista1;
import java.util.concurrent.ThreadLocalRandom;
public class atv8 implements Runnable{
    int X;
    public atv8(Integer X){
        this.X = X;
    }
    public void run(){
        for(int i=0;i<X;i++){
            String placa = gerarPlaca();
            System.out.println(placa);
        }
    }
    private String gerarPlaca(){
        StringBuilder placa = new StringBuilder(7);
        // Placas merco sul são LLLNLNN - L sendo letras e N sendo numeros.
        placa.append(GeradorLetraRandom());
        placa.append(GeradorLetraRandom());
        placa.append(GeradorLetraRandom());
        placa.append(ThreadLocalRandom.current().nextInt(10));
        placa.append(GeradorLetraRandom());
        placa.append(ThreadLocalRandom.current().nextInt(10));
        placa.append(ThreadLocalRandom.current().nextInt(10));
        return placa.toString();
    }
    private char GeradorLetraRandom(){
        //Gera um caracter aleatório entre 'A' (65) e 'Z' (90) da tabela ASCII
        return (char) ('A' + ThreadLocalRandom.current().nextInt(26));
    }
}