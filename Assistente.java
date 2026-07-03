package exmodulo26;

public class Assistente extends Funcionario{

    private String cargo = "Assistente";

    public Assistente(String nome) {
        super(nome);
    }

    public String getCargo() {
        return "Assistente";
    }

    @Override
    public boolean registrarPonto() {
        return true;
    }

    @Override
    public int maximoHorasDiaria() {
        return 11;
    }
}
