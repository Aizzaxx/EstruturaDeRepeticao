package flamingo.revisao.basico.exercicios.basico.EstruturaDeRepeticao;

import java.util.Scanner;

public class MenuWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Usuário cadastrado!");
                    break;
                case 2:
                    System.out.println("Listando usuários...");
                    break;
                case 3:
                    System.out.println("Sistema encerrado");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 3);

        sc.close();
    }
}