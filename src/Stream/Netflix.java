package Stream;

public class Netflix {

    public String usuario;
    public String ultimofilme;
    public String plano;
    public float mensalidade;
    public boolean ativo;

    // Construtor: Removido o ultimofilme dos parâmetros
    public Netflix(String plano, String usuario) {
        this.ativo = true;
        this.plano = plano;
        this.usuario = usuario;
        this.ultimofilme = ""; // Sempre inicia vazio, independente do usuário
        // Removida a linha this.mensalidade = mensalidade;

        if (plano.equalsIgnoreCase("basico")) {
            this.mensalidade = 25.90f;
        } else if (plano.equalsIgnoreCase("premium")) {
            this.mensalidade = 45.90f;
        } else if (plano.equalsIgnoreCase("familia")) {
            this.mensalidade = 60.90f;
        } else {
            this.mensalidade = 0.0f;
            System.out.println("Plano não reconhecido");
        }

    }

    // Getters e Setters
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getUltimofilme() { return ultimofilme; }
    public void setUltimofilme(String ultimofilme) { this.ultimofilme = ultimofilme; }

    public String getPlano() { return plano; }
    public void setPlano(String plano) { this.plano = plano; }

    public float getMensalidade() { return mensalidade; }
    public void setMensalidade(float mensalidade) { this.mensalidade = mensalidade; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    // Método corrigido para desativar a conta
    public void desativarConta() {
        this.ativo = false;
        System.out.println("A conta de " + this.usuario + " foi desativada.");
    }

    // Método para simular a ação de assistir um filme
    public void assistirFilme(String nomeFilme) {
        if (this.ativo) {
            this.ultimofilme = nomeFilme;
            System.out.println(this.usuario + " está assistindo: " + nomeFilme);
        } else {
            System.out.println("Conta inativa. Reative sua assinatura para assistir.");
        }
    }

    @Override
    public String toString() {
        return "Netflix{" +
                "ativo=" + ativo +
                ", usuario='" + usuario + '\'' +
                ", ultimofilme='" + ultimofilme + '\'' +
                ", plano='" + plano + '\'' +
                ", mensalidade=" + mensalidade +
                '}';
    }
}