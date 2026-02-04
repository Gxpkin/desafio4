public class ninjaBase implements Ninja{


    String nome;
    int idade;
    String habilidade;

    public ninjaBase() {
    }

    public ninjaBase(String nome, int idade, String habilidade) {
        this.nome = nome;
        this.idade = idade;
        this.habilidade = habilidade;
    }


    public void mostrarInformacoes() {
        System.out.println("Meu nome é: " + nome);
        System.out.println("Minha idade é: " + idade);
        System.out.println("Minha habilidade é: " + habilidade);


    }

    public void executarHabilidade() {
        System.out.println("Sua habilidade " + habilidade + " foi executada.");
    }
}
