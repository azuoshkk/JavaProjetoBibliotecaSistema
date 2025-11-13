public class Estoque {

    private Biblioteca biblioteca;

    public Estoque(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public void exibirRelatorioDeEstoque() {
        System.out.println("\n--- Relatório de Estoque (Acervo Completo) ---");
        if (biblioteca.getAcervo().isEmpty()) {
            System.out.println("O acervo está vazio.");
        } else {
            // Itera por todas as cópias e usa o método toString() de CopiaDeLivro
            biblioteca.getAcervo().forEach(System.out::println);
        }
        System.out.println("------------------------------------------------\n");
    }
}