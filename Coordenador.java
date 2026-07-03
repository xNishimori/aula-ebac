package exmodulo26;

public class Coordenador extends Funcionario{

    private String cargo = "Coordenador";

    public Coordenador(String nome) {
        super(nome);
    }

    public String getCargo() {
        return "Coordenador";
    }

    @Override
    public boolean registrarPonto() {
        return true;
    }

    @Override
    public int maximoHorasDiaria() {
        return 13;
    }
}
