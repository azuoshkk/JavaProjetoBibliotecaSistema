import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Biblioteca {

    // Agora armazenamos cópias individuais
    private List<CopiaDeLivro> acervo;

    public Biblioteca() {
        this.acervo = new ArrayList<>();
    }

    // Método para adicionar múltiplas cópias de um livro
    public void cadastrarLivro(String titulo, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            this.acervo.add(new CopiaDeLivro(titulo));
        }
        System.out.println("-> " + quantidade + " cópias de '" + titulo + "' cadastradas.");
    }

    // Busca a primeira cópia *disponível* pelo título
    public Optional<CopiaDeLivro> buscarCopiaDisponivel(String titulo) {
        return acervo.stream()
                .filter(copia -> copia.getTitulo().equalsIgnoreCase(titulo) && !copia.isEstaEmprestado())
                .findFirst();
    }

    // Busca uma cópia *específica* pelo seu ID único
    public Optional<CopiaDeLivro> buscarCopiaPorId(int idCopia) {
        return acervo.stream()
                .filter(copia -> copia.getIdCopia() == idCopia)
                .findFirst();
    }

    // Getter para o relatório de estoque
    public List<CopiaDeLivro> getAcervo() {
        return acervo;
    }
}