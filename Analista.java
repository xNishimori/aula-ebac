package exmodulo26;

public class Analista extends Funcionario{

    private String cargo = "Analista";

    public Analista(String nome) {
        super(nome);
    }

    public String getCargo() {
        return "Analista";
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
