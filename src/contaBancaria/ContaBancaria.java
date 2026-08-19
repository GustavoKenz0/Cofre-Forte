package contaBancaria;

import agencia.Agencia;
import cliente.Cliente;

import static agencia.Agencia.TAXA_SAQUE;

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
        if (this.saldo >= valor + TAXA_SAQUE){
            this.saldo -= valor + TAXA_SAQUE;
            return true;
        } else {
            System.out.println("Saldo insuficiente");
            return false;
        }
        }

    //CONSTRUTOR
    public ContaBancaria(String numeroConta, double saldo, Cliente titular,  Agencia agencia) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.titular = titular;
        this.agencia = agencia;

        agencia.registrarNovaConta();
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



