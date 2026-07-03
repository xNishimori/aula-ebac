package exmodulo26;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public abstract class Funcionario {

    private static int proximoId = 1;
    private int id;
    private String nome;
    private String cargo;
    private ArrayList<JornadaTrabalho> jornadas;

    public Funcionario(String nome) {
        this.id = proximoId++;
        this.nome = nome;
        this.jornadas = new ArrayList<>();
        this.cargo = getCargo();
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    protected void adicionarJornada(JornadaTrabalho jornada){
        jornadas.add(jornada);
    }

    public abstract boolean registrarPonto();

    public abstract int maximoHorasDiaria();

    public void registrarPonto(JornadaTrabalho jornada){
        if(!registrarPonto()){
            System.out.println(getCargo() + " não registra ponto.");
            return;
        }

        long horas = jornada.getHorasTrabalhada().toHours();
        if(horas > maximoHorasDiaria()){
            System.out.println("Limite de " + maximoHorasDiaria() + " horas execido para o cargo de " + getCargo() + ".");
            return;
        }

        adicionarJornada(jornada);
        System.out.println("Ponto registrado com sucesso");
    }

    public void listarJornadas(){
        if (jornadas.isEmpty()){
            System.out.println("Nenhum Horário registrado.");
        }
        System.out.println("Id: " + getId() + " | Funcionário: " + getNome());
         for (JornadaTrabalho j : jornadas) {
             System.out.println("******************" +
                     "\nData: " + j.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
                     "\nEntrada: " + j.getEntrada() +
                     "\nSaida: " + j.getSaida());

             long hora = j.getHorasTrabalhada().toHours();
             long min = j.getHorasTrabalhada().toMinutesPart();

             System.out.println("Horas trabalhadas: " + hora + "h" + min + "\n******************");
         }
    }

}
