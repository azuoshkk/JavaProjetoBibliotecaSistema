import java.time.LocalDateTime;

public class Notificacao {
    private int idNotificacao;
    private Usuário destinatario;
    private String mensagem;
    private LocalDateTime dataEnvio;
    private boolean lida;

    public Notificacao(int idNotificacao, Usuário destinatario, String mensagem) {
        this.idNotificacao = idNotificacao;
        this.destinatario = destinatario;
        this.mensagem = mensagem;
        this.dataEnvio = LocalDateTime.now();
        this.lida = false;
    }

    public void enviarNotificacao() {
        System.out.println("\n Notificação enviada para: " + destinatario.getNome());
        System.out.println("Mensagem: " + mensagem);
        System.out.println("Data de envio: " + dataEnvio);
    }

    public void marcarComoLida() {
        if (!lida) {
            lida = true;
            System.out.println("Notificação marcada como lida por: " + destinatario.getNome());
        } 
        else {
            System.out.println("Notificação já havia sido lida.");
        }
    }

    public void exibirDetalhes() {
        System.out.println("\nDetalhes da Notificação");
        System.out.println("ID: " + idNotificacao);
        System.out.println("Destinatário: " + destinatario.getNome());
        System.out.println("Mensagem: " + mensagem);
        System.out.println("Data de envio: " + dataEnvio);
        System.out.println("Status: " + (lida ? "Lida" : "Não lida"));
    }

    public int getIdNotificacao() { 
        return idNotificacao; 
    }
    public Usuário getDestinatario() { 
        return destinatario;
     }
    public String getMensagem() { 
        return mensagem; 
    }
    public boolean isLida() { 
        return lida; 
    }
    public void enviarMensagem(String mensagem) {
    System.out.println("\n Notificação: " + mensagem);
}
}