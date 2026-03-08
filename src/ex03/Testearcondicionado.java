package ex03;
public class Testearcondicionado {

    public static void main(String[] args) {

        //model 1
        ArCondicionado ar = new ArCondicionado("Samsung", "WindFree", 22);
        ar.ligar();
        ar.ajustarTemperatura(15);
        ar.ajustarTemperatura(40);
        ar.ajustarTemperatura(22);
        ar.modoTurboForca();

        // estado final
        System.out.println("\nEstado final:");
        System.out.println(ar);
    }
}