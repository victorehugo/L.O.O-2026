package ex01;

public class TesteCarro {

    public static void main(String[] args) {

        // Carro 1
        Carro obj1 = new Carro("Fiat", "Palio", 1.6f, 2020, "BRA2E19", "Azul");
        obj1.ligar(); // Alterado para minúscula
        obj1.acelerar(100); // Alterado para minúscula
        obj1.frear(50);
        System.out.println(obj1); // Removido o .toString() redundante
        System.out.println();

        // Carro 2
        Carro obj2 = new Carro("Honda", "Civic", 1.6f, 2020, "QXZ5M47", "Preto");
        obj2.ligar(); // Alterado para minúscula
        obj2.acelerar(120); // Alterado para minúscula
        obj2.frear(60);
        System.out.println(obj2); // Removido o .toString() redundante
        System.out.println();

        // Carro 3
        Carro obj3 = new Carro("Fiat", "Palio Adventure", 1.6f, 2020, "LRT8K63", "Cinza");
        System.out.println(obj3); // Imprimindo o carro que está desligado e parado

    }
}