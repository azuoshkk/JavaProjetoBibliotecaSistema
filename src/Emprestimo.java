import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Emprestimo {

    // Define o prazo padrão de empréstimo (em dias)
    private static final int DIAS_DE_EMPRESTIMO = 14;

    private Biblioteca biblioteca;
    private Multas sistemaMultas;
    private List<RegistroDeEmprestimo> emprestimosAtivos;

    public Emprestimo(Biblioteca biblioteca, Multas sistemaMultas) {
        this.biblioteca = biblioteca;
        this.sistemaMultas = sistemaMultas;
        this.emprestimosAtivos = new ArrayList<>();
    }

    public void realizarEmprestimo(String titulo) {
        System.out.println("\nTentando emprestar '" + titulo + "'...");

        // 1. Encontra uma cópia disponível na biblioteca
        Optional<CopiaDeLivro> copiaOpt = biblioteca.buscarCopiaDisponivel(titulo);

        if (copiaOpt.isPresent()) {
            CopiaDeLivro copia = copiaOpt.get();

            // 2. Define o estado da cópia como "emprestado"
            copia.setEstaEmprestado(true);

            // 3. Cria o registro do empréstimo
            LocalDate hoje = LocalDate.now();
            LocalDate dataDevolucao = hoje.plusDays(DIAS_DE_EMPRESTIMO);
            RegistroDeEmprestimo registro = new RegistroDeEmprestimo(copia.getIdCopia(), hoje, dataDevolucao);

            emprestimosAtivos.add(registro);

            System.out.println("-> SUCESSO: Empréstimo realizado!");
            System.out.println("   ID da Cópia: " + copia.getIdCopia());
            System.out.println("   Devolver até: " + dataDevolucao);
        } else {
            System.out.println("-> FALHA: Nenhuma cópia de '" + titulo + "' está disponível.");
        }
    }

    public void realizarDevolucao(int idCopia) {
        System.out.println("\nTentando devolver Cópia ID: " + idCopia + "...");

        // 1. Encontra o registro do empréstimo pelo ID da cópia
        Optional<RegistroDeEmprestimo> registroOpt = emprestimosAtivos.stream()
                .filter(r -> r.getIdCopia() == idCopia)
                .findFirst();

        if (registroOpt.isPresent()) {
            RegistroDeEmprestimo registro = registroOpt.get();

            // 2. Calcula a multa (se houver)
            double multa = sistemaMultas.calcularMulta(registro.getDataDevolucaoPrevista());

            if (multa > 0.0) {
                System.out.println("-> ATENÇÃO: Devolução com atraso!");
                System.out.printf("   Valor da Multa: R$ %.2f\n", multa);
            } else {
                System.out.println("-> Devolução dentro do prazo.");
            }

            // 3. Remove o registro dos empréstimos ativos
            emprestimosAtivos.remove(registro);

            // 4. Marca a cópia como disponível novamente na biblioteca
            biblioteca.buscarCopiaPorId(idCopia)
                    .ifPresent(copia -> copia.setEstaEmprestado(false));

            System.out.println("-> SUCESSO: Devolução registrada.");

        } else {
            System.out.println("-> FALHA: Não foi encontrado um empréstimo ativo para o ID " + idCopia);
        }
    }
    
}