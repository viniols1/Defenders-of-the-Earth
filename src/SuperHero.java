public class SuperHero {
    public String nome;
    public int nivelPoder;
    public int saude;

    public SuperHero(String nome, int nivelPoder, int saude) {
        this.nome = nome;
        this.nivelPoder = nivelPoder;
        this.saude = saude;
    }

    public void atacar() {
        System.out.println(nome + " realizou um ataque padrão!");
    }

    public void defender() {
        System.out.println(nome + " se posicionou para defender.");
    }

    public void usarHabilidadeEspecial() {
        System.out.println(nome + " usou uma habilidade genérica.");
    }
}