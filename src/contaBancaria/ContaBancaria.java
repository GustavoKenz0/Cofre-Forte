package contaBancaria;

import agencia.Agencia;
import cliente.Cliente;

public class ContaBancaria {
    private String numeroConta;
    private double saldo;
    private Cliente titular;
    private Agencia agencia;

    //DEPOSITAR
    public void depositar(double valor){

    }

    //SACAR
    public boolean sacar(double valor){
        return false;
        }

    //CONSTRUTOR
    public ContaBancaria(String numeroConta, double saldo, Cliente titular,  Agencia agencia) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.titular = titular;
        this.agencia = agencia;

    }

    //GETTERS
    public String getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getTitular() {
        return titular;
    }

}



