public class Livro {
    private String titulo;
    private boolean estaEmprestado;
    private int quantidadeEstoque; // 🔹 adicionado aqui

    public Livro(String titulo, int quantidadeEstoque) {
        this.titulo = titulo;
        this.estaEmprestado = false;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isEstaEmprestado() {
        return estaEmprestado;
    }

    public boolean emprestar() {
        if (this.estaEmprestado) {
            return false;
        }
        this.estaEmprestado = true;
        return true;
    }

    public boolean devolver() {
        if (!this.estaEmprestado) {
            return false;
        }
        this.estaEmprestado = false;
        return true;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    @Override
    public String toString() {
        String status = estaEmprestado ? "Emprestado" : "Disponível";
        return "Livro: " + titulo + " | Estoque: " + quantidadeEstoque + " | Status: " + status;
    }
}