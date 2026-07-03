package exmodulo26;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Cadastro {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaFuncionarios sistema = new SistemaFuncionarios();

        int opcao;
        do{
            System.out.println("***** Seja Bem Vindo ao RH *****\n" +
                            "1 - Cadastrar Funcionário\n" +
                            "2 - Registrar Ponto\n" +
                            "3 - Listar Funcionários\n" +
                            "4 - Listar Jornadas\n" +
                            "5 - Remover Funcionário\n" +
                            "0 - Sair");

            opcao = sc.nextInt();

            switch (opcao){
                case 1: //opções para cadastro de funcionário

                    System.out.println("1- Cadastrar Estagiário");
                    System.out.println("2- Cadastrar Assistente");
                    System.out.println("3- Cadastrar Coordenador");
                    System.out.println("4- Cadastrar Analista");
                    System.out.println("5- Cadastrar Gerente");
                    System.out.println("9- Voltar");

                    int tipo = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Nome do funcionário: ");
                    String nome = sc.nextLine();

                    switch(tipo){
                        case 1:
                            sistema.cadastrarFuncionario(new Estagiario(nome));
                            break;
                        case 2:
                            sistema.cadastrarFuncionario(new Assistente(nome));
                            break;
                        case 3:
                            sistema.cadastrarFuncionario(new Coordenador(nome));
                            break;
                        case 4:
                            sistema.cadastrarFuncionario(new Analista(nome));
                            break;
                        case 5:
                            sistema.cadastrarFuncionario(new Gerente(nome));
                            break;
                        default:
                            System.out.println("Opcao inválida");
                            break;
                    }
                    break;
                case 2: //Registrar Ponto
                    System.out.println("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if(!sistema.podeRegistrarPonto(id)){
                        break;
                    }

                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    System.out.println("Data: (dd/MM/AAAA");
                    LocalDate data = LocalDate.parse(sc.nextLine(), formatter);


                    System.out.println("Horário de entrada: (HH:mm");
                    LocalTime entrada = LocalTime.parse(sc.nextLine());

                    System.out.println("Horário de Saida: (HH:mm");
                    LocalTime saida = LocalTime.parse(sc.nextLine());

                    try {
                        JornadaTrabalho jornada = new JornadaTrabalho(data, entrada, saida);
                        sistema.registrarPonto(id, jornada);
                    }catch (IllegalArgumentException e){
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 3: //Listar Funcionários
                    sistema.listarFuncionarios();
                    break;
                case 4: //Listar jornada de trabalho por ID
                    System.out.println("ID: ");
                    id = sc.nextInt();
                    sistema.listarJornadas(id);
                    break;
                case 5: //Excluir funcionário
                    System.out.println("ID: ");
                    id = sc.nextInt();
                    sistema.removerFuncionario(id);
                    break;
                case 0:
                    System.out.println("Encerrando");
                    break;
                default:
                    System.out.println("Opção inválida");
            }

        }while (opcao != 0);
        sc.close();



    }



}
