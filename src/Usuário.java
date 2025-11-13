
public abstract class Usuário {
    
private int idUsuario ;
private String nome;
private String cpf;
private int dataNascimento;
private String email;
private int telefone;
private String endereco;
private String senha;
private String status;

public Usuário (int idUsuario, String cpf, int dataNascimento, String email, int telefone, String endereco, String status, String nome, String senha){
    this.cpf = cpf;
    this.dataNascimento = dataNascimento;
    this.email = email;
    this.endereco = endereco;
    this.idUsuario = idUsuario;
    this.nome = nome;
    this.senha = senha;
    this.status = status;
    this.telefone = telefone;
    
}

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public int getDataNascimento() {
        return dataNascimento;
    }
    
    public void setDataNascimento(int dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public int getTelefone() {
        return telefone;
    }
    
    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }
    
    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getSenha() {
        return senha;
    }
    
    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }

    public void apresentarInformacoes() {
     
    }
}

