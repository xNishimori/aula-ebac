package exmodulo26;

public class Gerente extends Funcionario{

    public Gerente(String nome) {
        super(nome);
    }

    @Override
    public String getCargo() {
        return "Gerente";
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
