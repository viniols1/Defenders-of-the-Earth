public class StrongHero extends SuperHero {
    public StrongHero(String nome, int nivelPoder, int saude) {
        super(nome, nivelPoder, saude);
    }

    @Override
    public void atacar() {
        System.out.println(nome + " desferiu um soco esmagador que estremeceu o chão!");
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println(nome + " levantou uma rocha gigantesca e a arremessou contra o alvo!");
    }
}