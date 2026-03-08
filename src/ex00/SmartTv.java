package ex00;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class SmartTv {
    private String marca, modelo;
    private int volume;
    private boolean net;


    // construtor sem parâmetros
    public SmartTv(){
        this.marca = "iNDEFINIDO";
        this.modelo = "INDEFINIDO";
        this.volume = 0;
        this.net = false;
    }
    // construtor com parâmetro
    public SmartTv(String marca, String modelo, int volume){
        this.marca = marca; this.modelo = modelo;
        this.setVolume(volume);
        this.net = false;
    }


    // altera o valor de volume
    public void setVolume (int volume){
        if (volume >= 0 && volume <= 100){
            this.volume = volume;
        }
        else System.out.println("Volume inválido");
    }
    // obter o valor do volume
    public int getVolume(){
        return this.volume;
    }



    public void setMarca(String marca){
        this.marca = marca;
    }
    public String getMarca(){
        return this.marca;
    }



    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    public String getModelo() {
        return modelo;
    }



    public void entraryoutube(){
        if (!this.ConectInternet()){
            this.ConectInternet();
            System.out.println("Abrindo YouTube");
        }
        else{
            System.out.println("Internet não encontrada");
        }
    }


    private boolean ConectInternet(){
        System.out.println("Buscando sinal de wifi");
        System.out.println("Buscando credenciais");
        System.out.println("Autenticando IP do roteador");

        int randomico = (int) 9;
        return false;
    }


    public void aumentarVolume(int x){
        this.setVolume(this.volume + x);
    }

    public void diminuiVolume (int x){
        this.setVolume(this.volume - x);
    }




    public String toString(){
        return "Marca: " + this.marca +
                " Modelo " + this.modelo +
                " Volume: " + this.volume;
    }
}
