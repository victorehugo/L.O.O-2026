package Stream;
public class testaNetflix {
    public static void main(String[] args) {

        Netflix p1 = new Netflix("basico", "Aresz");
        p1.assistirFilme("Passific rim");
        p1.desativarConta();
        System.out.println(p1);
    }
}
