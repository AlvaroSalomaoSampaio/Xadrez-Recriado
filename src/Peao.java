public class Peao extends Peca{
    private boolean jaJogado;
    public Peao(int posX, int posY, String cor) {
        super(posX, posY, cor);
        this.jaJogado = false;
    }    
    @Override
    public void aoMover() {
        this.jaJogado = true;
    }
    @Override
    public boolean isPlayable(Tabuleiro tabuleiro, String destino) {
        int destY = corrigirPosY(destino);
        int destX = corrigirPosX(destino);
        int variacaoX = destX - getPosX();
        int variacaoY = destY - getPosY();
        int direcao;
        if (getCor().equalsIgnoreCase("black")) {
            direcao = -1;
        } else {
            direcao = 1;
        }
            
        // Movimento para frente (1 casa) - só se a casa estiver vazia
        if (variacaoX == 0 && variacaoY == direcao) {
            return tabuleiro.getPeca(destY, destX) == null;
        }

        // Movimento inicial (2 casas) - casa do meio e destino precisam estar vazias
        if (variacaoX == 0 && !jaJogado && variacaoY == direcao * 2) {
            Peca casaDoMeio = tabuleiro.getPeca(getPosY() + direcao, getPosX());
            Peca pecaDestino = tabuleiro.getPeca(destY, destX);
            return casaDoMeio == null && pecaDestino == null;
        }
        
        // Captura na diagonal (1 casa para a esquerda ou direita na diagonal)
        if (Math.abs(variacaoX) == 1 && variacaoY == direcao) {
            Peca pecaDestino = tabuleiro.getPeca(destY, destX);
            // Só pode se houver uma peça e ela for de cor oposta (inimiga)
            if (pecaDestino != null && !pecaDestino.getCor().equalsIgnoreCase(this.getCor())) {
                return true;
            }
        }
        return false;
    }
}