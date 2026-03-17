package examples;

public class Teste {

    static void main(String[] args) {

        var a = new A();
        a.imprimir("Sergio", "Mendes");
    }
}

class A {

    public void imprimir(String nome) {
        System.out.println("Olá, " + nome);
    }

    public void imprimir(String nome, String sobrenome) {
        System.out.println("Olá, " + nome + " " + sobrenome);
    }
}
