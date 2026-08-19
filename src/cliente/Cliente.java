package cliente;

import java.util.Objects;

public class Cliente {
    private String cpf;
    private String nome;
    private String email;

    //CONSTRUTOR
    public Cliente(String cpf, String nome, String email) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
    }

    //GETTERS
    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    //SETTERS
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //EQUALS
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(cpf, cliente.cpf);
    }

    //HASHCODE
    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }

    //TOSTRING
    @Override
    public String toString() {
        return "Cliente{" +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
