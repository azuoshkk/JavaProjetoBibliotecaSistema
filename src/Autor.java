import java.util.List;
import java.util.ArrayList;

public class Autor extends Usuário{

    private String biografia;
    private String nacionalidade;
    private List<Livro> obrasPublicadas;
    private String pseudonimo;

    public Autor(int idUsuario, String cpf, String email, int dataNascimento, String endereco, int telefone, String status, String nome, String senha, String biografia, String nacionalidade, String pseudonimo) {
        super(idUsuario, cpf, dataNascimento, email, telefone, endereco, status, nome, senha);
        this.biografia = biografia;
        this.nacionalidade = nacionalidade;
        this.pseudonimo = pseudonimo;
        this.obrasPublicadas = new ArrayList<>();
    }


    public String getBiografia() {
        return biografia;
    }

   
    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    
    public String getNacionalidade() {
        return nacionalidade;
    }

    
    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    
    public List<Livro> getObrasPublicadas() {
        return obrasPublicadas;
    }

    
    public void setObrasPublicadas(List<Livro> obrasPublicadas) {
        this.obrasPublicadas = obrasPublicadas;
    }

    
    public String getPseudonimo() {
        return pseudonimo;
    }

    
    public void setPseudonimo(String pseudonimo) {
        this.pseudonimo = pseudonimo;
    }
   
  
    public void adicionarObra(Livro livro) {
        this.obrasPublicadas.add(livro);
        System.out.println("Nova obra '" + livro.getTitulo() + "' adicionada ao autor " + getNome());
    }

  
    public void removerObra(Livro livro) {
        if (this.obrasPublicadas.remove(livro)) {
            System.out.println("Obra '" + livro.getTitulo() + "' removida do autor " + getNome());
        } else {
            System.out.println("ERRO: Obra não localizada na lista deste autor.");
        }
    }

  
    @Override
    public void apresentarInformacoes() {
        System.out.println("PERFIL DO AUTOR");
        
        System.out.println("Nome: " + getNome());
        System.out.println("Email: " + getEmail());
        System.out.println("Status: " + getStatus());
        System.out.println("Nacionalidade: " + getNacionalidade());
        System.out.println("Obras Publicadas (Quantidade): " + getObrasPublicadas().size()); // Usa o .size()
        System.out.println("Pseudonimo: " + getPseudonimo());
    }


    
}

