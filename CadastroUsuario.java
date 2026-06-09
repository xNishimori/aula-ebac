package exmodulo26;

import java.util.Scanner;

public class CadastroUsuario {

    public static void cadastrarUsuario(String nome, int idade) throws IdadeInvalidaException{

        if (idade < 18) {
            throw new IdadeInvalidaException("Idade inválida, o usuário precisa ser maior de idade para cadastrar");
        }
        System.out.println("usuário "+ nome + ", foi cadastrado com sucesso.");

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Digite a sua idade: ");
        int idade = sc.nextInt();

        try {
            cadastrarUsuario(nome, idade);
        } catch (IdadeInvalidaException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Processo de cadastro finalizado");
        }
    }
}
