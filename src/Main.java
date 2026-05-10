public class Main {
    public static void main(String[] args) {
        FlyingHero heroiVoador = new FlyingHero("Falcão de Prata", 85, 100);
        StrongHero heroiForte = new StrongHero("Gigante de Rocha", 95, 150);
        SpeedHero heroiVeloz = new SpeedHero("Relâmpago Azul", 80, 90);

        System.out.println("--- INICIANDO TESTE DOS DEFENSORES DA TERRA --- \n");

        heroiVoador.atacar();
        heroiVoador.defender();
        heroiVoador.usarHabilidadeEspecial();
        System.out.println();

        heroiForte.atacar();
        heroiForte.defender();
        heroiForte.usarHabilidadeEspecial();
        System.out.println();

        heroiVeloz.atacar();
        heroiVeloz.defender();
        heroiVeloz.usarHabilidadeEspecial();

        System.out.println("\n--- TESTE FINALIZADO COM SUCESSO ---");
    }
}