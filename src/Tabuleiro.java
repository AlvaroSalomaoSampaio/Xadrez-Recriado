import java.util.Scanner;
public class Tabuleiro {
    private Scanner Entrada = new Scanner(System.in);
    private Peca[][] tabuleiro = new Peca[8][8];
    private String turn;
    private boolean fimDeJogo = false;
    private boolean empateProposto = false;
    private void setEmpateProposto(boolean empateProposto) {
        this.empateProposto = empateProposto;
    }
    private boolean getEmpateProposto() {
        return this.empateProposto;
    }
    public void setTurn(String turn) {
        this.turn = turn;
    }
    public boolean getFimdeJogo() {
        return fimDeJogo;
    }
    public void setFimDeJogo(boolean fimDeJogo) {
        this.fimDeJogo = fimDeJogo;
    }
    public String getTurn() {
        return turn;
    }
    public void criarTabuleiro() {
        //Peões
        for (int i = 0; i<8; i++) {
            tabuleiro[6][i] = new Peao(i, 6, "black");
            tabuleiro[1][i] = new Peao(i, 1, "white"); 
        }
        //Torres
        tabuleiro[7][7] = new Torre(7, 7, "black");
        tabuleiro[0][7] = new Torre(7, 0, "white");
        tabuleiro[7][0] = new Torre(0, 7, "black");
        tabuleiro[0][0] = new Torre(0, 0, "white");
        //Cavalos
        tabuleiro[7][6] = new Cavalo(6, 7, "black");
        tabuleiro[0][6] = new Cavalo(6, 0, "white");
        tabuleiro[7][1] = new Cavalo(1, 7, "black");
        tabuleiro[0][1] = new Cavalo(1, 0, "white");
        //Bispos
        tabuleiro[7][5] = new Bispo(5, 7, "black");
        tabuleiro[0][5] = new Bispo(5, 0, "white");
        tabuleiro[7][2] = new Bispo(2, 7, "black");
        tabuleiro[0][2] = new Bispo(2, 0, "white");
        //Reis
        tabuleiro[7][4] = new Rei(4, 7, "black");
        tabuleiro[0][4] = new Rei(4, 0, "white");
        //Damas
        tabuleiro[7][3] = new Dama(3, 7, "black");
        tabuleiro[0][3] = new Dama(3, 0, "white");
        setTurn("White");
        this.mostrarTabuleiro(getTurn());
    }
    public void mostrarTabuleiro(String cor) {
        if (cor.equalsIgnoreCase("black")) {
            System.out.println("   h   g   f   e   d   c   b   a");
            for (int y = 0; y < 8; y++) {
                System.out.print((y + 1)+" ");
                for (int x = 7; x >= 0; x--) {
                    if (tabuleiro[y][x]==null) {
                        System.out.print("|  |");
                    } else {
                    System.out.print("|"+tabuleiro[y][x]+"|");
                    }
                }
                System.out.print("\n");
            }
        } else {
            for (int y = 0; y < 8; y++) {
                for (int x = 7; x >= 0; x--) {
                    if (tabuleiro[7-y][7-x]==null) {
                        System.out.print("|  |");
                    } else {
                    System.out.print("|"+tabuleiro[7-y][7-x]+"|");
                    }
                }
                System.out.print(" "+ (8 - y));
                System.out.print("\n");
            }
            System.out.println("  a   b   c   d   e   f   g   h");
        }
    }
    public Peca getPeca(int y, int x) {
        if (y < 0 || y > 7 || x < 0 || x > 7) {
            return null;
        }
        return this.tabuleiro[y][x];
    }
    public int corrigirPosX(String casa) {
        String letras = "abcdefgh";
        for (int i = 0; i<letras.length();i++) {
            if (letras.charAt(i)==casa.charAt(0)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Essa casa não existe\n");
    }
    public int corrigirPosY(String casa) {
        String num = ""+casa.charAt(1);
        return Integer.parseInt(num)-1; 
    }
    public boolean casaValida(String casa) {
        if (casa.length() != 2) {
            return false;
        }
        char letra = casa.charAt(0);
        char numero = casa.charAt(1);
        return letra >= 'a' && letra <= 'h' && numero >= '1' && numero <= '8';
    }
    public Peca encontrarRei(String cor) {
        for (int y = 0; y<8; y++) {
            for (int x = 0; x<8; x++) {
                Peca peca = tabuleiro[y][x];
                if (peca instanceof Rei && peca.getCor().equalsIgnoreCase(cor)) {
                    return peca;
                }
            }
        }
        return null;    
    }
    public boolean reiEmXeque(String cor) {
        Peca rei = encontrarRei(cor);
        if (rei==null) {
            return false;
        }
        for (int y = 0; y<8; y++) {
            for (int x = 0; x<8; x++) {
                Peca peca = tabuleiro[y][x];
                if (peca!=null && !peca.getCor().equalsIgnoreCase(rei.getCor()) && peca.isPlayable(this, rei.infoPosicao())) {
                    return true;
                }
            }
        }
        return false;
    }
    public boolean deixaReiEmXeque(Peca peca, int destY, int destX) {
        int posY = peca.getPosY();
        int posX = peca.getPosX();

        Peca pecaDestino = tabuleiro[destY][destX];

        boolean enPassant = possivelEnPassant(peca, destY, destX);
        Peca peaoCapturado = null;

        // Guarda e retira temporariamente o alvo do en passant.
        if (enPassant) {
            peaoCapturado = tabuleiro[posY][destX];
            tabuleiro[posY][destX] = null;
        }

        // Simula o movimento.
        tabuleiro[posY][posX] = null;
        tabuleiro[destY][destX] = peca;
        peca.setPosX(destX);
        peca.setPosY(destY);

        // Guarda o resultado antes de desfazer a simulação.
        boolean ficouEmXeque = reiEmXeque(peca.getCor());

        // Restaura o movimento.
        tabuleiro[posY][posX] = peca;
        tabuleiro[destY][destX] = pecaDestino;
        peca.setPosX(posX);
        peca.setPosY(posY);

        // Devolve o peão capturado à sua casa.
        if (enPassant) {
            tabuleiro[posY][destX] = peaoCapturado;
        }

        return ficouEmXeque;
    }
    public String nomeDaCasa(int y, int x) {
        String letras = "abcdefgh";
        return "" + letras.charAt(x) + (y + 1);
    }
    public boolean possuiJogadaLegal(String cor) {
        for (int y = 0; y<8; y++) {
            for (int x = 0; x<8; x++) {
            Peca peca = tabuleiro[y][x];
                if (peca == null || !peca.getCor().equalsIgnoreCase(cor)) {
                    continue; // casa vazia ou peça de outra cor
                }
                for (int destY = 0; destY < 8; destY++) {
                    for (int destX = 0; destX < 8; destX++) {
                        Peca pecaDestino = tabuleiro[destY][destX];
                        // destino sem peça da mesma cor (também descarta a própria casa)
                        if (pecaDestino != null && pecaDestino.getCor().equalsIgnoreCase(cor)) {
                            continue;
                        }
                        // a peça consegue fazer esse movimento?
                        boolean movimentoComum = peca.isPlayable(this, nomeDaCasa(destY, destX));

                        boolean enPassant =
                            possivelEnPassant(peca, destY, destX);

                        if (!movimentoComum && !enPassant) {
                            continue;
                        }
                        // o rei não fica em xeque?
                        if (!deixaReiEmXeque(peca, destY, destX)) {
                            return true; // achou uma jogada legal
                        }
                    }
                }
            }
        }
        return false; 
    }
    public boolean possivelRoque(String cor, int destY, int destX) {
        // Evita acessar posições fora do tabuleiro.
        if (destY < 0 || destY > 7 || destX < 0 || destX > 7) {
            return false;
        }

        Peca rei = encontrarRei(cor);
        Peca torre = tabuleiro[destY][destX];

        // Primeiro verifica se as peças existem e são adequadas.
        if (!(rei instanceof Rei)) {
            System.out.println("Rei não encontrado.");
            return false;
        }

        if (!(torre instanceof Torre)) {
            System.out.println("O destino deve ser uma torre.");
            return false;
        }

        if (!torre.getCor().equalsIgnoreCase(cor)) {
            System.out.println("A torre deve ser da mesma cor que o rei.");
            return false;
        }

        int linhaInicial;

        if (cor.equalsIgnoreCase("white")) {
            linhaInicial = 0;
        } else {
            linhaInicial = 7;
        }

        // Confirma as posições iniciais.
        if (rei.getPosY() != linhaInicial || rei.getPosX() != 4) {
            return false;
        }

        if (torre.getPosY() != linhaInicial || (torre.getPosX() != 0 && torre.getPosX() != 7)) {
            return false;
        }

        // Nenhuma das duas peças pode ter se movimentado.
        if (rei.getJaJogado() || torre.getJaJogado()) {
            return false;
        }

        if (reiEmXeque(cor)) {
            return false;
        }

        int variacaoX = torre.getPosX() - rei.getPosX();
        int direcao;

        if (variacaoX > 0) {
            direcao = 1;
        } else {
            direcao = -1;
        }

        // Todas as casas entre rei e torre precisam estar vazias.
        for (int i = 1; i < Math.abs(variacaoX); i++) {
            int x = rei.getPosX() + i * direcao;

            if (tabuleiro[rei.getPosY()][x] != null) {
                return false;
            }
        }

        // O rei não pode atravessar nem terminar em casa atacada.
        for (int i = 1; i <= 2; i++) {
            int x = rei.getPosX() + i * direcao;

            if (deixaReiEmXeque(rei, rei.getPosY(), x)) {
                return false;
            }
        }

        return true;
    }
    public void realizarRoque(Peca rei, Peca torre) {
        // Guarda as posições originais.
        int linha = rei.getPosY();
        int colunaRei = rei.getPosX();
        int colunaTorre = torre.getPosX();
        // Define as colunas de destino.
        int destinoRei;
        int destinoTorre;

        if (colunaTorre > colunaRei) {
            // Roque pequeno
            destinoRei = 6;
            destinoTorre = 5;
        } else {
            // Roque grande
            destinoRei = 2;
            destinoTorre = 3;
        }
        tabuleiro[linha][destinoRei] = rei;
        tabuleiro[linha][colunaRei] = null;
        tabuleiro[linha][destinoTorre] = torre;
        tabuleiro[linha][colunaTorre] = null;

        // Atualiza as posições internas.
        rei.setPosX(destinoRei);
        torre.setPosX(destinoTorre);

        // Registra que as duas peças já se movimentaram.
        rei.aoMover();
        torre.aoMover();
    }
    public boolean possivelEnPassant(Peca peao, int destY, int destX) {
        // peao é um Peao?
        if (!(peao instanceof Peao)) {
            return false;
        }
        
        // Destino precisa estar dentro do tabuleiro.
        if (destX < 0 || destX > 7 || destY < 0 || destY > 7) {
            return false;
        }

        // destino está vazio?
        if ((tabuleiro[destY][destX]!=null)) {
            return false;
        }

        int variacaoX = destX - peao.getPosX();
        int variacaoY = destY - peao.getPosY();
        int direcao;
        int linhaNecessaria;

        if (peao.getCor().equalsIgnoreCase("black")) {
            direcao = -1;
            linhaNecessaria = 3;
        } else {
            direcao = 1;
            linhaNecessaria = 4;
        }

        if (peao.getPosY() != linhaNecessaria) {
            return false;
        }
        
        // é um movimento em diagonal?
        if (!(Math.abs(variacaoX) == 1 && variacaoY == direcao)) {
            return false;
        }
        
        Peca peaoAlvo = tabuleiro[peao.getPosY()][peao.getPosX()+variacaoX];

        if (!(peaoAlvo instanceof Peao)) {
            return false;
        }

        if (peaoAlvo.getCor().equalsIgnoreCase(peao.getCor())) {
            return false;
        }

        if (!peaoAlvo.isVunerable()) {
            return false;
        }

        return true;
    }
    public void realizarEnPassant(Peca peca, int destY, int destX) {
        int posY = peca.getPosY();
        int posX = peca.getPosX();
        tabuleiro[posY][destX] = null;
        tabuleiro[posY][posX] = null;
        tabuleiro[destY][destX] = peca;
        peca.setPosX(destX);
        peca.setPosY(destY);
        peca.aoMover();
    }
    public void moverPeca() {
        boolean jogadaFeita = false;
        while (!jogadaFeita) {
            System.out.println("Digite 'desistir' para finalizar o jogo ou 'empate' para propor empate.");
            System.out.println("Turno atual: " + this.getTurn());
            System.out.print("Digite a casa de origem: ");
            String origem = Entrada.next().toLowerCase();
            if (!casaValida(origem)) {
                System.out.println("Casa inválida! Use uma letra de a a h e um número de 1 a 8 (exemplo: e2)\n");
                continue;
            }
            System.out.print("Digite a casa de destino: ");
            String destino = Entrada.next().toLowerCase();
            if (!casaValida(destino)) {
                System.out.println("Casa inválida! Use uma letra de a a h e um número de 1 a 8 (exemplo: e2)\n");
                continue;
            }

            if (origem.equalsIgnoreCase("desistir") || destino.equalsIgnoreCase("desistir")) {
                if (getTurn().equalsIgnoreCase("white")) {
                    System.out.println("Jogador de pretas venceu por desistência");
                    setFimDeJogo(true);
                    continue;
                } else {
                    System.out.println("Jogador de brancas venceu por desistência");
                    setFimDeJogo(true);
                    continue;
                }
            }

            if (origem.equalsIgnoreCase("empate") || destino.equalsIgnoreCase("empate")) {
                if (getEmpateProposto()) {
                    System.out.println("Empate aceito por decisão mútua");
                    setFimDeJogo(true);
                    continue;
                } else {
                    System.out.println("Empate será proposto");
                    setEmpateProposto(true);
                    continue;
                }
            }

            int origY = corrigirPosY(origem);
            int origX = corrigirPosX(origem);
            int destY = corrigirPosY(destino);
            int destX = corrigirPosX(destino);

            Peca peca = tabuleiro[origY][origX];
            Peca pecaDestino = tabuleiro[destY][destX];
            if (peca == null) {
                System.out.println("Não há peça na casa de origem!\n");
                continue;
            }
            if (!peca.getCor().equalsIgnoreCase(this.getTurn())) {
                System.out.println("Essa peça é de outra cor!");
                continue;
            }

            if (origX == destX && origY == destY) {
                System.out.println("Origem e destino são a mesma casa!\n");
                continue;
            }

            boolean tentativaDeRoque = peca instanceof Rei && pecaDestino instanceof Torre && pecaDestino.getCor().equalsIgnoreCase(peca.getCor());

            if (tentativaDeRoque) {
                if (!possivelRoque(peca.getCor(), destY, destX)) {
                    System.out.println("Roque inválido!\n");
                    continue;
                }

                realizarRoque(peca, pecaDestino);

            } else {
                // Validações do movimento comum.
                if (pecaDestino != null && pecaDestino.getCor().equalsIgnoreCase(peca.getCor())) {
                    System.out.println("Não é possível capturar uma peça da mesma cor!\n");
                    continue;
                }

                boolean enPassant = possivelEnPassant(peca, destY, destX);

                // Se não for en passant, precisa ser um movimento comum válido.
                if (!enPassant && !peca.isPlayable(this, destino)) {
                    System.out.println("Movimento inválido para essa peça!\n");
                    continue;
                }

                // Verifica a segurança do rei antes de executar qualquer captura.
                if (deixaReiEmXeque(peca, destY, destX)) {
                    System.out.println("Essa jogada deixa seu rei em xeque!\n");
                    continue;
                }

                // Executa apenas um dos dois movimentos.
                if (enPassant) {
                    realizarEnPassant(peca, destY, destX);
                } else {
                    tabuleiro[destY][destX] = peca;
                    tabuleiro[origY][origX] = null;
                    peca.setPosX(destX);
                    peca.setPosY(destY);
                    peca.aoMover();
                }
            }
            
            for (int y = 0; y < 8; y++) {
                for (int x = 0; x < 8; x++) {
                    Peca pecaAtual = tabuleiro[y][x];

                    if (pecaAtual != null) {
                        pecaAtual.setVunerable(false);
                    }
                }
            }

            if (peca instanceof Peao && Math.abs(destY - origY) == 2) {
                peca.setVunerable(true);
            }

            if (peca instanceof Peao) {
                boolean ultimaFileira = (peca.getCor().equalsIgnoreCase("White") && peca.getPosY()==7 || (peca.getCor().equalsIgnoreCase("Black") && peca.getPosY()==0));
                if (ultimaFileira) {
                    System.out.println("Qual peça seu peão vai se tornar?\n");
                    Peca promovida = null;
                    while (promovida==null) {
                        System.out.println("Promover para qual peça? Torre, bispo, cavalo ou dama:");
                        String escolha = Entrada.next().toLowerCase();
                        switch (escolha) {
                            case "torre":
                                promovida = new Torre(peca.getPosX(), peca.getPosY(), peca.getCor());
                            break;
                            case "bispo":
                                promovida = new Bispo(peca.getPosX(), peca.getPosY(), peca.getCor());
                                break;
                            case "cavalo":
                                promovida = new Cavalo(peca.getPosX(), peca.getPosY(), peca.getCor());
                                break;
                            case "dama":
                                promovida = new Dama(peca.getPosX(), peca.getPosY(), peca.getCor());
                                break;
                            default:
                                System.out.println("Peça inválida. Tente de novo");
                                break;
                        }
                    }
                    tabuleiro[peca.getPosY()][peca.getPosX()] = promovida;
                }
            }
            if (getTurn().equalsIgnoreCase("White")) {
                setTurn("Black");
            } else {
                setTurn("White");
            }
            this.mostrarTabuleiro(getTurn());

            boolean emXeque = reiEmXeque(getTurn());
            boolean temJogadaLegal = possuiJogadaLegal(getTurn());
            
            if (!temJogadaLegal) {
                if (emXeque) {
                    if (getTurn().equalsIgnoreCase("white")) {
                        System.out.println("Xeque-mate! O jogador de pretas venceu!");
                    } else {
                        System.out.println("Xeque-mate! O jogador de brancas venceu!");
                    }
                    
                } else {
                    System.out.println("Empate - Afogamento");
                }
                setFimDeJogo(true);
            } else if (emXeque) {
                System.out.println("Xeque!");
            }
            jogadaFeita = true;
        }
    }
}