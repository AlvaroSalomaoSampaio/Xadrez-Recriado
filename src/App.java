public class App {
    public static void main(String[] args) throws Exception {
        Tabuleiro t1 = new Tabuleiro();
        t1.criarTabuleiro();
        while (!t1.getFimdeJogo()) {
            t1.moverPeca();
        }
    }
}