public class SpeedHero extends SuperHero {
    public SpeedHero(String nome, int nivelPoder, int saude) {
        super(nome, nivelPoder, saude);
    }

    @Override
    public void atacar() {
        System.out.println(nome + " desferiu uma sequência de mil socos em um segundo!");
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println(nome + " correu tão rápido que criou uma imagem residual para confundir o inimigo!");
    }
}