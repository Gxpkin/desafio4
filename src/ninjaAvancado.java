public class ninjaAvancado extends ninjaBase implements Ninja{





    String especialidade;



    public ninjaAvancado(String nome, int idade, String habilidade,  String especialidade) {
        this.nome = nome;
        this.idade = idade ;
        this.habilidade = habilidade;
        this.especialidade = especialidade;
    }

    public void mostrarEspecialidade(){
        System.out.println("Minha especialidade é: " + especialidade);
    }
}
