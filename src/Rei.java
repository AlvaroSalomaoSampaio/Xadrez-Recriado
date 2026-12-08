public class Rei extends Peca{
    private boolean jaJogado;
    public Rei(int posX, int posY, String cor) {
        super(posX, posY, cor);
        this.jaJogado = false;
    }
    @Override
    public void aoMover() {
        this.jaJogado = true;
    }
    public boolean getJaJogado() {
        return jaJogado;
    }
    public void setJaJogado(boolean jaJogado) {
        this.jaJogado = jaJogado;
    }
    @Override
    public boolean isPlayable(Tabuleiro tabuleiro, String destino) {
        int destY = corrigirPosY(destino);
        int destX = corrigirPosX(destino);
        int variacaoX = destX - getPosX();
        int variacaoY = destY - getPosY();
        boolean direitaCima = variacaoX==1 && variacaoY==-1;
        boolean esquerdaCima = variacaoX==-1 && variacaoY==-1;
        boolean esquerdaBaixo = variacaoX==-1 && variacaoY==1;
        boolean direitaBaixo = variacaoX==1 && variacaoY==1;
        boolean direita = variacaoX==1 && variacaoY==0;
        boolean esquerda = variacaoX==-1 && variacaoY==0;
        boolean cima = variacaoY==-1 && variacaoX==0;
        boolean baixo = variacaoY==1 && variacaoX==0;
        if (!(direitaCima||direitaBaixo||direita||esquerdaCima||esquerdaBaixo||esquerda||cima||baixo)) {
            return false;
        }
        return true;
    }
}  