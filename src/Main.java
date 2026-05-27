import Controller.Cliente_DAO;
import Model.Cliente;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente(0,
                "Gustavo",
                "45454546512",
                "32043kk");

        Cliente_DAO dao = new Cliente_DAO();

        dao.cadastrar(cliente);
    }
}