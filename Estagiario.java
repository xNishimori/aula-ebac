package exmodulo26;

public class Estagiario extends Funcionario{

    private String cargo = "Estagiário";

    public Estagiario(String nome) {
        super(nome);
    }

    public String getCargo() {
        return "Estagiário";
    }

    @Override
    public boolean registrarPonto() {
        return false;
    }

    @Override
    public int maximoHorasDiaria() {
        return 0;
    }
}
