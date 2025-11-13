import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        Biblioteca biblioteca = new Biblioteca();
        Estoque estoque = new Estoque(biblioteca);
        Multas sistemaMultas = new Multas();
        Emprestimo servicoEmprestimo = new Emprestimo(biblioteca, sistemaMultas);
        List<Leitor> leitores = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        // Popula biblioteca
        System.out.println("Inicializando acervo...");
        biblioteca.cadastrarLivro("Titanic", 3);
        biblioteca.cadastrarLivro("1984", 2);
        biblioteca.cadastrarLivro("Duna", 1);

        int opcao = 0;
        while (opcao != 8) {
            exibirMenu();
            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        cadastrarLeitor(scanner, leitores);
                        break;
                    case 2:
                        exibirLeitores(leitores);
                        break;
                    case 3:
                        atualizarLeitor(scanner, leitores);
                        break;
                    case 4:
                        removerLeitor(scanner, leitores);
                        break;
                    case 5:
                        if (leitores.isEmpty()) {
                            System.out.println("É necessário cadastrar pelo menos um leitor antes de emprestar livros.");
                            break;
                        }
                        System.out.print("Digite o título do livro para emprestar: ");
                        String tituloEmprestimo = scanner.nextLine();
                        servicoEmprestimo.realizarEmprestimo(tituloEmprestimo);
                        break;
                    case 6:
                        if (leitores.isEmpty()) {
                            System.out.println("É necessário cadastrar um leitor antes de devolver livros.");
                            break;
                        }
                        System.out.print("Digite o ID da cópia para devolver: ");
                        int idCopia = scanner.nextInt();
                        servicoEmprestimo.realizarDevolucao(idCopia);
                        break;
                    case 7:
                        estoque.exibirRelatorioDeEstoque();
                        break;
                    case 8:
                        System.out.println("Encerrando o sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERRO: Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n--- Sistema de Biblioteca ---");
        System.out.println("Data Atual: " + LocalDate.now());
        System.out.println("1. Cadastrar Leitor");
        System.out.println("2. Listar Leitores");
        System.out.println("3. Atualizar Dados de Leitor");
        System.out.println("4. Remover Leitor");
        System.out.println("5. Realizar Empréstimo");
        System.out.println("6. Realizar Devolução");
        System.out.println("7. Ver Relatório de Estoque");
        System.out.println("8. Sair");
        System.out.print("Escolha uma opção: ");
    }

    // --- CADASTRAR LEITOR ---
    private static void cadastrarLeitor(Scanner scanner, List<Leitor> leitores) {
        System.out.println("\n--- Cadastro de Leitor ---");
        try {
            System.out.print("ID do Usuário: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("CPF: ");
            String cpf = scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            System.out.print("Ano de Nascimento:");
            int dataNascimento = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Endereço: ");
            String endereco = scanner.nextLine();

            System.out.print("Telefone (NÚMEROS): ");
            int telefone = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Status (Ativo/Inativo): ");
            String status = scanner.nextLine();

            System.out.print("Senha: ");
            String senha = scanner.nextLine();

            System.out.print("Limite de Empréstimos: ");
            int limite = scanner.nextInt();
            scanner.nextLine();

            Leitor novoLeitor = new Leitor(id, cpf, email, dataNascimento, endereco, telefone, status, nome, senha, limite);
            leitores.add(novoLeitor);
            System.out.println("Leitor cadastrado com sucesso!");
        } catch (InputMismatchException e) {
            System.out.println("ERRO: Valor inválido. Cadastro cancelado.");
            scanner.nextLine();
        }
    }

    // --- LISTAR LEITORES ---
    private static void exibirLeitores(List<Leitor> leitores) {
        System.out.println("\n--- Leitores Cadastrados ---");
        if (leitores.isEmpty()) {
            System.out.println("Nenhum leitor cadastrado ainda.");
            return;
        }
        for (Leitor leitor : leitores) {
            leitor.apresentarInformacoes();
            System.out.println("--------------------------------------");
        }
    }

    // --- ATUALIZAR LEITOR ---
    private static void atualizarLeitor(Scanner scanner, List<Leitor> leitores) {
        System.out.println("\n--- Atualizar Dados do Leitor ---");
        if (leitores.isEmpty()) {
            System.out.println("Nenhum leitor cadastrado ainda.");
            return;
        }

        System.out.print("Digite o ID do leitor a ser atualizado: ");
        int idBusca = scanner.nextInt();
        scanner.nextLine();

        for (Leitor leitor : leitores) {
            if (leitor.getIdUsuario() == idBusca) {
                System.out.println("Leitor encontrado: " + leitor.getNome());
                System.out.print("Novo email: ");
                String novoEmail = scanner.nextLine();
                System.out.print("Novo endereço: ");
                String novoEndereco = scanner.nextLine();
                System.out.print("Novo status: ");
                String novoStatus = scanner.nextLine();

                leitor.setEmail(novoEmail);
                leitor.setEndereco(novoEndereco);
                leitor.setStatus(novoStatus);
                System.out.println("Dados atualizados com sucesso!");
                return;
            }
        }

        System.out.println("Nenhum leitor encontrado com esse ID.");
    }

    // --- REMOVER LEITOR ---
    private static void removerLeitor(Scanner scanner, List<Leitor> leitores) {
        System.out.println("\n--- Remover Leitor ---");
        if (leitores.isEmpty()) {
            System.out.println("Nenhum leitor cadastrado ainda.");
            return;
        }

        System.out.print("Digite o ID do leitor a ser removido: ");
        int idRemove = scanner.nextInt();
        scanner.nextLine();

        Leitor leitorParaRemover = null;
        for (Leitor leitor : leitores) {
            if (leitor.getIdUsuario() == idRemove) {
                leitorParaRemover = leitor;
                break;
            }
        }

        if (leitorParaRemover != null) {
            leitores.remove(leitorParaRemover);
            System.out.println("Leitor removido com sucesso!");
        } else {
            System.out.println("Nenhum leitor encontrado com esse ID.");
        }
    }
}