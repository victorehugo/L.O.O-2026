package ex03;
public class ArCondicionado {

    // atributos privados
    private String marca;
    private String modelo;
    private int temperatura;
    private boolean ligado;

    // construtor sem parâmetros
    public ArCondicionado() {
        this.marca = "Generico";
        this.modelo = "Standard";
        this.temperatura = 24;
        this.ligado = false;
    }

    // construtor com parâmetros
    public ArCondicionado(String marca, String modelo, int temperatura) {
        this.marca = marca;
        this.modelo = modelo;
        setTemperatura(temperatura);
        this.ligado = false;
    }

    // getters
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setTemperatura(int temperatura) {
        if (temperatura >= 16 && temperatura <= 30) {
            this.temperatura = temperatura;
        } else {
            System.out.println("Erro: temperatura deve estar entre 16°C e 30°C.");
        }
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    // métodos públicos
    public void ligar() {
        ligado = true;
        System.out.println("Ar condicionado ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Ar condicionado desligado.");
    }

    public void ajustarTemperatura(int novaTemp) {
        if (ligado) {
            setTemperatura(novaTemp);
        } else {
            System.out.println("Não é possível ajustar a temperatura. O aparelho está desligado.");
        }
    }

    public void modoTurboForca() {
        if (ligado) {
            ResfriamentoRapido();
        } else {
            System.out.println("Não é possível ativar o modo Turbo. O aparelho está desligado.");
        }
    }

    // método privado
    private void ResfriamentoRapido() {
        System.out.println("Aumentando rotação do compressor...");
        System.out.println("Ligando ventilação máxima...");
        System.out.println("Modo Turbo ativado!");
        setTemperatura(16);
    }

    // toString
    public String toString() {
        String status = ligado ? "Ligado" : "Desligado";

        return "Marca: " + marca +
                "\nModelo: " + modelo +
                "\nTemperatura: " + temperatura + "°C" +
                "\nStatus: " + status;
    }
}