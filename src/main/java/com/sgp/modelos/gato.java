public class Animal {

    private String raca;
    private int idade;
    private String nome;

     
    public Animal(String nome, int idade, String raca) {
        this.nome = nome;
        this.idade = idade;
        this.raca = raca;
    }

   
    public Animal() {
        this.nome = "Teste";
        this.idade = 0;
        this.raca = "Desconhecida";
    }

    public void barulho() {
        System.out.println("O animal " + nome + " é da raça " + raca + 
                   " e tem " + idade + " anos.");
    }

     
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getRaca() {
        return raca;
    }

  
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    @Override
    public String toString() {
        return "Animal [nome=" + nome + 
               ", idade=" + idade + 
               ", raca=" + raca + "]";
    }
}