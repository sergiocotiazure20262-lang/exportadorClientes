package examples;

public class Lampada implements Dispositivo {

    @Override
    public void ligar() {
        System.out.println("Lampada acesa.");
    }

    @Override
    public void desligar() {
        System.out.println("Lampada apagada.");
    }
}
