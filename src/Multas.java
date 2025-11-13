import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Multas {

    // Define o valor da multa por dia de atraso
    private static final double MULTA_POR_DIA = 2.50; // R$ 2,50

    /**
     * Calcula a multa com base na data prevista de devolução.
     * Usa a data ATUAL como data de devolução real.
     */
    public double calcularMulta(LocalDate dataPrevista) {
        LocalDate dataAtual = LocalDate.now();

        // Calcula o número de dias entre a data prevista e a data atual
        long diasAtraso = ChronoUnit.DAYS.between(dataPrevista, dataAtual);

        // Se os dias de atraso forem positivos, calcula a multa
        if (diasAtraso > 0) {
            return diasAtraso * MULTA_POR_DIA;
        }

        // Sem atraso, sem multa
        return 0.0;
    }
}