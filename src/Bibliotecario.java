

public class Bibliotecario extends Usuário{
    
    private String cargo; 

    private String turno; 

    private double salario;

    public Bibliotecario(int idUsuario, String cpf, String email, int dataNascimento, String endereco, int telefone, String status, String nome, String senha, String cargo, double salario, String turno) {
        super(idUsuario, cpf, dataNascimento, email, telefone, endereco, status, nome, senha);
        this.cargo = cargo;
        this.salario = salario;
        this.turno = turno;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    public String getTurno() {
        return turno;
    }
    
    public void setTurno(String turno) {
        this.turno = turno;
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    @Override
    public void apresentarInformacoes() {
        System.out.println("------------------------------------");
        System.out.println("--- FICHA COMPLETA DO BIBLIOTECÁRIO ---");
        
    
        System.out.println("ID de Usuário: " + getIdUsuario());
        System.out.println("Nome: " + getNome());
        System.out.println("Status: " + getStatus());
        System.out.println("Email: " + getEmail());
        System.out.println("Telefone: " + getTelefone());
        System.out.println("O cargo é: " + this.cargo);
        System.out.println("Turno " + this.turno);
        System.out.println("Salario : " + this.salario);
        System.out.println("------------------------------------");
    }

}
