public class principal {
    static void main() {


        System.out.println("Info ninja");

        ninjaBase narutoClassico = new ninjaBase("Naruto Uzumaki", 12,"Clones" );
        narutoClassico.mostrarInformacoes();
        narutoClassico.executarHabilidade();

        System.out.println("==============================");
        System.out.println("                              ");
        System.out.println("==============================");

        ninjaAvancado sasukeShippuden = new ninjaAvancado("Sasuke Uchiha", 24, "Chidori","Sharingan/Rinnegan");
        sasukeShippuden.mostrarInformacoes();
        sasukeShippuden.executarHabilidade();
        sasukeShippuden.mostrarEspecialidade();
    }
}
