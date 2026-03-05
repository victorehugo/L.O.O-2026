package ex02;

public class Conta {
    // 1. Atributos
    public int numeroConta;
    public int agencia;
    public String nomeCliente;
    public float saldo;
    public boolean status;

    // 2. Método Construtor
    public Conta(int numeroConta, int agencia, String nomeCliente) {
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.nomeCliente = nomeCliente;
        this.saldo = 0.0f; // Inicia zerado
        this.status = true; // Inicia ativa
    }

    // 3. Métodos de Comportamento

    // Depositar
    public void depositar(float valor) {
        if (this.status) { // Verifica se a conta está ativa
            this.saldo += valor;
            System.out.println("Sucesso: Depósito de R$ " + valor + " realizado na conta de " + this.nomeCliente + ".");
        } else {
            System.out.println("Erro: Conta inativa. Não é possível realizar depósitos.");
        }
    }

    // Sacar
    public void sacar(float valor) {
        if (!this.status) {
            System.out.println("Erro: Conta inativa para " + this.nomeCliente + ".");
        } else if (this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Sucesso: Saque de R$ " + valor + " realizado. Saldo atual: R$ " + this.saldo);
        } else {
            System.out.println("Erro: Saldo insuficiente para " + this.nomeCliente + ". Saldo atual: R$ " + this.saldo);
        }
    }

    // Encerrar Conta
    public void encerrarConta() {
        if (this.saldo == 0) {
            this.status = false;
            System.out.println("Sucesso: A conta de " + this.nomeCliente + " foi encerrada.");
        } else {
            System.out.println("Erro: A conta possui saldo de R$ " + this.saldo + ". Saque todo o valor antes de encerrar.");
        }
    }

    // toString (formatado)
    @Override
    public String toString() {
        return "--- Dados da Conta ---\n" +
                "Número: " + this.numeroConta + "\n" +
                "Agência: " + this.agencia + "\n" +
                "Cliente: " + this.nomeCliente + "\n" +
                "Saldo: R$ " + this.saldo + "\n" +
                "Status: " + (this.status ? "Ativa" : "Encerrada") + "\n" +
                "----------------------";
    }
}