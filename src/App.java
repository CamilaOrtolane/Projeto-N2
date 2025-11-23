import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        ArvoreBinaria arvore = new ArvoreBinaria();

        int opc = -1;

        // Loop do menu.
        while (opc != 0) {

            // Menu
            System.out.println("============ MENU ===============");
            System.out.println("1 - Inserir aluno");
            System.out.println("2 - Buscar matrícula");
            System.out.println("3 - Listar todos (em ordem)");
            System.out.println("0 - Sair");
            System.out.println("==================================");
            
            opc = entrada.nextInt();
            entrada.nextLine(); 


            switch (opc) {

                case 1:
                    // Inserindo aluno
                    System.out.print("Informe a matrícula: ");
                    int matricula = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Informe o nome: ");
                    String nome = entrada.nextLine();

                    System.out.print("Informe o curso: ");
                    String curso = entrada.nextLine();

                    arvore.adicionar(matricula, nome, curso);
                    System.out.println("Aluno inserido com sucesso!");
                    System.out.println(" ");
                    System.out.println("----------------------------------");
                    System.out.println(" ");
                    break;

                  


                case 2:
                    // Buscar por matrícula
                    System.out.print("Digite a matrícula para buscar: ");
                    int busca = entrada.nextInt();
                    entrada.nextLine();

                    arvore.procurar(busca);
                    System.out.println(" ");
                    System.out.println("----------------------------------");
                    System.out.println(" ");
                    break;


                case 3:
                    // Listar todos
                    System.out.println("Lista de alunos em ordem:");
                    arvore.mostrarEmOrdem();
                    System.out.println(" ");
                    System.out.println("----------------------------------");
                    System.out.println(" ");
                    break;


                case 0:
                    System.out.println("Encerrando o programa...");
                    System.out.println(" ");
                    System.out.println("----------------------------------");
                    System.out.println(" ");
                    break;


                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }

        }

        entrada.close();
    }
}

