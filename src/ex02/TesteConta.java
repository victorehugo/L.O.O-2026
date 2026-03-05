package ex02;

public class TesteConta {

    public static void main(String[] args) {

        // 1. Instancie um objeto c1 para o cliente "João Silva".
        System.out.println(">>> CRIANDO CONTA JOÃO SILVA <<<");
        Conta c1 = new Conta(1010, 1, "João Silva");

        // 2. Depósito de R$ 500,00.
        c1.depositar(500.0f);

        // 3. Saque de R$ 200,00.
        c1.sacar(200.0f);
        System.out.println(c1);

        // 4. Criando conta Maria
        System.out.println("\n>>> CRIANDO CONTA MARIA SOUZA <<<");
        Conta c2 = new Conta(2020, 1, "Maria Souza");

        // 5. Tentando sacar sem saldo
        c2.sacar(50.0f);
        System.out.println(c2);

        // 6. Tentando encerrar com saldo
        System.out.println("\n>>> TENTANDO ENCERRAR CONTA JOÃO SILVA <<<");
        c1.encerrarConta();

        // 7. Zerando e encerrando
        System.out.println("\n>>> ZERANDO E ENCERRANDO CONTA JOÃO SILVA <<<");
        c1.sacar(300.0f);
        c1.encerrarConta();
        System.out.println(c1);
    }
}