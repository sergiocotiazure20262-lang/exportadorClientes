package examples;

import java.util.Scanner;

public class Main {

    static void main(String[] args) {

        //Criando um objeto mas sem inicializa-lo
        Dispositivo dispositivo;

        try(var scanner = new Scanner(System.in)) {

            System.out.print("Escolha (1) Lampada ou (2) Alarme ou (3) Arcondicionado: ");
            var opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    dispositivo = new Lampada(); //Polimorfismo
                    break;
                case "2":
                    dispositivo = new Alarme(); //Polimorfismo
                    break;
                case "3":
                    dispositivo = new ArCondicionado(); //Polimorfismo
                    break;
                default:
                    System.out.println("\nOpção inválida.");
                    return;
            }

            var botao = new Botao();
            botao.apertarBotao(dispositivo);
        }
    }
}
