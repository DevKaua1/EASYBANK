package Model;

public class Cliente {
    private int idcliente;
    private String nomecli;
    private String cpfcli;
    private String senha;

    public Cliente(
            int idcliente,
            String nomecli,
            String cpfcli,
            String senha
    ) {
        this.idcliente = idcliente;
        this.nomecli = nomecli;
        this.cpfcli = cpfcli;
        this.senha = senha;
    }


    public String getNomecli() {
        return nomecli;
    }

    public String getCpfcli() {
        return cpfcli;
    }

    public String getSenha() {
        return senha;
    }

}