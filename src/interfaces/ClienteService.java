package interfaces;

import entities.Cliente;

public interface ClienteService {

    /*
        Método abstrato
     */
    void exportar(Cliente cliente) throws Exception;
}
