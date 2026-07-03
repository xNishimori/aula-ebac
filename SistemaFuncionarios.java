package exmodulo26;

import java.util.ArrayList;

public class SistemaFuncionarios {

    private ArrayList<Funcionario> funcionarios;

    public SistemaFuncionarios(){
        funcionarios = new ArrayList<>();
    }

    public void cadastrarFuncionario(Funcionario funcionario){
        funcionarios.add(funcionario);
        System.out.println("Funcionário cadastrado com sucesso!");
    }

    private Funcionario buscarFuncionario(int id){
        for(Funcionario f : funcionarios){
            if(f.getId() == id) {
                return f;
            }
        }
        return null;
    }

    public void registrarPonto(int id, JornadaTrabalho jornadas){

        Funcionario funcionario = buscarFuncionario(id);

        if(funcionario == null){
            System.out.println("Funcionário não encontrado");
            return;
        }
        funcionario.registrarPonto(jornadas);
    }

    public void listarFuncionarios(){
        if(funcionarios.isEmpty()){
            System.out.println("Nenhum funcionário cadastrado");
            return;
        }

        for(Funcionario f : funcionarios){
            System.out.println("\nID: " + f.getId());
            System.out.println("Nome: " + f.getNome());
            System.out.println("Cargo: " + f.getCargo());
        }
    }

    public void listarJornadas(int id) {

        Funcionario funcionario = buscarFuncionario(id);

        if (funcionario != null) {
            funcionario.listarJornadas();
        } else {
            System.out.println("Funcionário não encontrado.");
        }
    }

    public void removerFuncionario (int id){
        Funcionario funcionario = buscarFuncionario(id);
        if(funcionario == null){
            System.out.println("Funcionário não encontrado");
            return;
        }
        funcionarios.remove(funcionario);
        System.out.println("Funcionário removido com sucesso");
    }

    public boolean podeRegistrarPonto(int id){
        Funcionario funcionario = buscarFuncionario(id);

        if(funcionario == null){
            System.out.println("Funcionário não encontrado.");
        }
        if(!funcionario.registrarPonto()){
            System.out.println(funcionario.getCargo() + " não registra ponto.");
            return false;
        }
        return true;
    }

}
