import java.time.LocalDate;

public class RegistroDeEmprestimo {

    private int idCopia;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

   

    public RegistroDeEmprestimo(int idCopia, LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista) {
        this.idCopia = idCopia;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    public int getIdCopia() {
        return idCopia;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    @Override
    public String toString() {
        return "Registro [ID Cópia: " + idCopia +
                ", Data Prevista: " + dataDevolucaoPrevista + "]";
    }
}