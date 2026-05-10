public class FlyingHero extends SuperHero {
    public FlyingHero(String nome, int nivelPoder, int saude) {
        super(nome, nivelPoder, saude);
    }

    @Override
    public void atacar() {
        System.out.println(nome + " mergulhou do céu para um ataque aéreo devastador!");
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println(nome + " voou em alta velocidade criando um tornado de vento!");
    }
}