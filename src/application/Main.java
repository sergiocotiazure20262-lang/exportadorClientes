package application;

import entities.Cliente;
import entities.Endereco;
import interfaces.ClienteService;
import services.ClienteServiceJSON;
import services.ClienteServiceXML;

import java.util.Scanner;
import java.util.UUID;

public class Main {

    static void main(String[] args) {

        var cliente = new Cliente();

        cliente.setId(UUID.randomUUID());
        cliente.setNome("Sergio Mendes");
        cliente.setEmail("sergio.coti@gmail.com");
        cliente.setCpf("123.456.789-00");

        cliente.setEndereco(new Endereco());

        cliente.getEndereco().setLogradouro("Av Rio Branco");
        cliente.getEndereco().setNumero("185");
        cliente.getEndereco().setComplemento("Sala 307");
        cliente.getEndereco().setBairro("Centro");
        cliente.getEndereco().setCidade("Rio de Janeiro");
        cliente.getEndereco().setUf("RJ");
        cliente.getEndereco().setCep("20040-007");

        try (var scanner = new Scanner(System.in))
        {
            ClienteService service;

            System.out.print("Escolha (1)XML ou (2)JSON: ");
            var opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    service = new ClienteServiceXML(); //Polimorfismo
                    break;
                case "2":
                    service = new ClienteServiceJSON(); //Polimorfismo
                    break;
                default:
                    System.out.println("Opção inválida!");
                    return;
            }

            service.exportar(cliente);

            System.out.println("\nDados exportados com sucesso.");
        }
        catch(Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
