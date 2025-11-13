import java.util.List;
import java.util.ArrayList;

public class Leitor extends Usuário {

    private int limiteEmprestimos;
    private List<Emprestimo> listaEmprestimosAtivos;
    private List<Multas> multasPendentes;
    private List<Livro> listaDesejos;
    private List<Emprestimo> historicoEmprestimos;

    public Leitor(int idUsuario, String cpf, String email, int dataNascimento, String endereco, int telefone, String status, String nome, String senha, int limiteEmprestimos) {
        super(idUsuario, cpf, dataNascimento, email, telefone, endereco, status, nome, senha);
        this.limiteEmprestimos = limiteEmprestimos;
        this.listaEmprestimosAtivos = new ArrayList<>();
        this.multasPendentes = new ArrayList<>();
        this.listaDesejos = new ArrayList<>();
        this.historicoEmprestimos = new ArrayList<>();
    }

    // Getters e Setters
    public int getLimiteEmprestimos() {
        return limiteEmprestimos;
    }

    public void setLimiteEmprestimos(int limiteEmprestimos) {
        this.limiteEmprestimos = limiteEmprestimos;
    }

    public List<Emprestimo> getListaEmprestimosAtivos() {
        return listaEmprestimosAtivos;
    }

    public void setListaEmprestimosAtivos(List<Emprestimo> listaEmprestimosAtivos) {
        this.listaEmprestimosAtivos = listaEmprestimosAtivos;
    }

    public List<Multas> getMultasPendentes() {
        return multasPendentes;
    }

    public void setMultasPendentes(List<Multas> multasPendentes) {
        this.multasPendentes = multasPendentes;
    }

    public List<Livro> getListaDesejos() {
        return listaDesejos;
    }

    public void setListaDesejos(List<Livro> listaDesejos) {
        this.listaDesejos = listaDesejos;
    }

    public List<Emprestimo> getHistoricoEmprestimos() {
        return historicoEmprestimos;
    }

    public void setHistoricoEmprestimos(List<Emprestimo> historicoEmprestimos) {
        this.historicoEmprestimos = historicoEmprestimos;
    }

    // MÉTODOS DE COMPORTAMENTO 

    // Adiciona um empréstimo à lista de ativos
    public void adicionarEmprestimo(Emprestimo emprestimo) {
        if (this.listaEmprestimosAtivos.size() < this.limiteEmprestimos) {
            this.listaEmprestimosAtivos.add(emprestimo);
            System.out.println("Empréstimo registrado para " + getNome() + ".");
        } else {
            System.out.println("ERRO: Leitor " + getNome() + " atingiu o limite de " + this.limiteEmprestimos + " empréstimos.");
        }
    }

    // Remove um empréstimo da lista ativa e adiciona ao histórico
    public void removerEmprestimo(Emprestimo emprestimo) {
        boolean removido = this.listaEmprestimosAtivos.remove(emprestimo);
        if (removido) {
            this.historicoEmprestimos.add(emprestimo);
            System.out.println("Devolução registrada para " + getNome() + ".");
        } else {
            System.out.println("ERRO: Empréstimo não localizado na lista de ativos.");
        }
    }

    // Adiciona multa à lista
    public void adicionarMulta(Multas multa) {
        this.multasPendentes.add(multa);
        System.out.println("Multa registrada para " + getNome() + ".");
    }

    // Remove multa após pagamento
    public void pagarMulta(Multas multa) {
        boolean paga = this.multasPendentes.remove(multa);
        if (paga) {
            System.out.println("Multa paga com sucesso por " + getNome() + ".");
        } else {
            System.out.println("ERRO: Nenhuma multa correspondente encontrada.");
        }
    }

    // Adiciona um livro à lista de desejos
    public void adicionarNaListaDesejos(Livro livro) {
        this.listaDesejos.add(livro);
        System.out.println("Livro '" + livro.getTitulo() + "' adicionado à lista de desejos de " + getNome() + ".");
    }

    // Remove um livro da lista de desejos
    public void removerDaListaDesejos(Livro livro) {
        this.listaDesejos.remove(livro);
        System.out.println("Livro '" + livro.getTitulo() + "' removido da lista de desejos.");
    }

    // Exibe todas as informações do leitor
    @Override
    public void apresentarInformacoes() {
        System.out.println("\nFICHA DO LEITOR");
        System.out.println("ID de Usuário: " + getIdUsuario());
        System.out.println("Nome: " + getNome());
        System.out.println("Email: " + getEmail());
        System.out.println("Livros Emprestados: " + this.listaEmprestimosAtivos.size());
        System.out.println("Multas Pendentes: " + this.multasPendentes.size());
        System.out.println("Livros na Lista de Desejos: " + this.listaDesejos.size());
        System.out.println("Total no Histórico: " + this.historicoEmprestimos.size());
    }
}