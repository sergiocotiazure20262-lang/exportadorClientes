package examples;

public class ArCondicionado implements Dispositivo {

    @Override
    public void ligar() {
        System.out.println("Arcondicionado gelando.");
    }

    @Override
    public void desligar() {
        System.out.println("Arcondicionado desligado.");
    }
}
