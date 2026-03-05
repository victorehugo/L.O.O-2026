package ex01;
public class Carro {
    public String marca, modelo, cor, placa;
    public float potencia, velocidade; // Removida a variável "frear"
    public int ano;
    boolean motor; // Removida a variável "desligar"

    // Método construtor
    public Carro(String marca, String modelo, float potencia, int ano, String placa, String cor) {
        this.marca = marca;
        this.modelo = modelo;
        this.potencia = potencia;
        this.ano = ano;
        this.placa = placa;
        this.cor = cor;
        this.motor = false;
        this.velocidade = 0;
    }

    // Ligar o carro (Letra minúscula)
    public void ligar() {
        if (!this.motor) { // só liga se o motor estiver desligado
            this.motor = true;
            System.out.println("Motor foi ligado.");
        }
    }

    // Desligar o carro
    public void desligar() {
        if (this.motor) { // só desliga se estiver ligado
            this.motor = false;
            this.velocidade = 0;
            System.out.println("Motor foi desligado.");
        }
    }

    // Acelerar o carro (Letra minúscula e lógica corrigida)
    public void acelerar(float x) {
        if (this.motor) { // Tudo isso só acontece se o motor estiver ligado
            this.velocidade += x;

            // Limite de velocidade aplicado à velocidade total, não ao incremento
            if (this.velocidade > 120) {
                this.velocidade = 120; // Trava no limite em vez de voltar para 80
                System.out.println("Velocidade máxima de 120 atingida!");
            }
        } else {
            System.out.println("Não é possível acelerar, o carro está desligado.");
        }
    }

    // Frear o carro (Lógica corrigida)
    public void frear(float x) {
        if (this.motor) {
            this.velocidade -= x;

            // Se a freada for muito forte, a velocidade não fica negativa, apenas zera.
            if (this.velocidade < 0) {
                this.velocidade = 0;
            }
            System.out.println("O carro reduziu a velocidade. Velocidade atual: " + this.velocidade);
        }
    }

    public String toString() {
        return " Marca: " + this.marca +
                " Modelo: " + this.modelo +
                " Placa: " + this.placa +
                " Ano: " + this.ano +
                " Motor: " + (this.motor ? "Ligado" : "Desligado") +
                " Velocidade: " + this.velocidade;
    }
}