package PlacarBasquete;

public class testaPlacar {

    public static void main(String[] args) {

        Placar jogo = new Placar("Sesi Franca", "Flamengo");

        System.out.println(jogo);

        jogo.registrarPonto("casa", 2);
        jogo.registrarPonto("visitante", 3);
        jogo.registrarPonto("casa", 1);
        jogo.registrarPonto("casa", 3);

        System.out.println(jogo);

        jogo.registrarTempo();
        System.out.println(jogo);

        jogo.registrarTempo();
        jogo.registrarTempo();
        jogo.registrarTempo();

        System.out.println(jogo);
    }
}