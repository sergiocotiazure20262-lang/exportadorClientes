package examples;

public class Alarme implements Dispositivo {

    @Override
    public void ligar() {
        System.out.println("Alarme disparado.");
    }

    @Override
    public void desligar() {
        System.out.println("Alarme desligado.");
    }
}
