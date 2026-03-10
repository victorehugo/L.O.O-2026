package PlacarBasquete;

public class Placar {

    public String timeDaCAsa, timeVisitante;
    public int pontosDaCasa, pontosVisitantes, tempo;

    // construtor
    public Placar(String timeDaCAsa, String timeVisitante) {
        this.timeDaCAsa = timeDaCAsa;
        this.timeVisitante = timeVisitante;
        this.pontosDaCasa = 0;
        this.pontosVisitantes = 0;
        this.tempo = 1;
    }

    public void registrarPonto(String time, int tipo){
        if (time.equalsIgnoreCase("casa")){
            this.pontosDaCasa += tipo;
        }
        else if (time.equalsIgnoreCase("visitante")) {
            this.pontosVisitantes += tipo;
        }
    }

    public void registrarTempo(){
        if (this.tempo < 4){
            this.tempo++;
        } else {
            System.out.println("\n");
            System.out.println("O jogo terminou");
        }
    }

    @Override
    public String toString() {
        return this.timeDaCAsa + " [" + this.pontosDaCasa + "] x [" +
                this.pontosVisitantes + "] " + this.timeVisitante +
                " - Período: " + this.tempo;
    }
}