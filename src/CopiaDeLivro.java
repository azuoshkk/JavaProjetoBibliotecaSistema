public class CopiaDeLivro {

    private static int proximoId = 1; // Contador estático para IDs únicos

    private int idCopia;
    private String titulo;
    private boolean estaEmprestado;

    public CopiaDeLivro(String titulo) {
        this.idCopia = proximoId++;
        this.titulo = titulo;
        this.estaEmprestado = false;
    }

    public int getIdCopia() {
        return idCopia;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isEstaEmprestado() {
        return estaEmprestado;
    }

    public void setEstaEmprestado(boolean estaEmprestado) {
        this.estaEmprestado = estaEmprestado;
    }

    @Override
    public String toString() {
        String status = estaEmprestado ? "Emprestado" : "Disponível";
        return "ID: " + idCopia + " | Título: " + titulo + " (Status: " + status + ")";
    }
}