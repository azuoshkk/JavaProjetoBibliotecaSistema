import java.time.LocalDate;

public class Compra {
    private String titulo;
    private double valor;
    private String formaPagamento;
    private LocalDate dataCompra;

    public Compra(String titulo, double valor, String formaPagamento) {
        this.titulo = titulo;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.dataCompra = LocalDate.now();
    }

    public String getTitulo() {
        return titulo;
    }

    public double getValor() {
        return valor;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public LocalDate getDataCompra() {
        return dataCompra;
    }

    @Override
    public String toString() {
        return "Título: " + titulo +
                " Valor: R$ " + valor +
                " Pagamento: " + formaPagamento +
                " Data: " + dataCompra;
    }
}