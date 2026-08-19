package agencia;

public class Agencia {
    public static final String NOME_BANCO = "JavaBank";
    public static final double TAXA_SAQUE = 5.0;
    private int totalContaAbertas;

    public void registrarNovaConta(){
        totalContaAbertas++;
    }

    public int getTotalContaAbertas() {
        return totalContaAbertas;
    }
}
