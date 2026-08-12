package atividadeLista1;

public class atv11Main {
    public static void main(String[] args) {
        System.out.println("Foi iniciada a construção do Carro\n");

        // Definição das threads para cada parte do carro
        Thread chassi = new Thread(new atv11PartCar("Chassi"));
        Thread motor = new Thread(new atv11PartCar("Motor"));
        Thread lataria = new Thread(new atv11PartCar("Lataria"));
        Thread rodas = new Thread(new atv11PartCar("Rodas e Pneus"));
        Thread pintura = new Thread(new atv11PartCar("Pintura"));

        // Inicia a execução de todas as threads ao mesmo tempo (concorrência)
        chassi.start();
        motor.start();
        lataria.start();
        rodas.start();
        pintura.start();

        try {
            // O comando join() bloqueia a thread Main até que a thread alvo termine.
            // Precisamos fazer isso para todas as peças para garantir que o carro inteiro terminou.
            chassi.join();
            motor.join();
            lataria.join();
            rodas.join();
            pintura.join();

            // Esta linha só será alcançada após TODAS as threads acima finalizarem
            System.out.println("\nA construção do carro foi finalizada");

        } catch (InterruptedException e) {
            System.out.println("O processo de montagem principal foi interrompido.");
        }
    }
}