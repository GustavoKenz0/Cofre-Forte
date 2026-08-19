package main;

import agencia.Agencia;
import cliente.Cliente;
import contaBancaria.ContaBancaria;

public class MainTeste{
public static void main(String[] args) {
    Cliente c1 = new Cliente("21324324", "joao", "joao@email.com");
    Cliente c2 = new Cliente("21324324", "pedro", "pedro@email.com");
    Agencia agencia = new Agencia();

    if (c1.equals(c2)) {
        System.out.println("Clientes iguais");
    } else {
        System.out.println("Clientes nao iguais");
    }

    ContaBancaria cb = new ContaBancaria("3443", 50.0, c1, agencia);
    cb.sacar(50.0);
    System.out.println(cb.getSaldo());


    System.out.println(agencia.getTotalContaAbertas());
}
}
