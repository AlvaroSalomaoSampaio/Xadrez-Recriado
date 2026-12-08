public class Cavalo extends Peca{
    public Cavalo(int posX, int posY, String cor) {
        super(posX, posY, cor);
    }
    @Override
    public void aoMover() {
    }

    @Override
    public boolean isPlayable(Tabuleiro tabuleiro, String destino) {
        int destY = corrigirPosY(destino);
        int destX = corrigirPosX(destino);
        int variacaoX = destX - getPosX();
        int variacaoY = destY - getPosY();
        boolean direitaCima = variacaoX==2 && variacaoY==-1;
        boolean cimaDireita = variacaoX==1 && variacaoY==-2;
        boolean esquerdaCima = variacaoX==-2 && variacaoY==-1;
        boolean cimaEsquerda = variacaoX==-1 && variacaoY==-2;
        boolean esquerdaBaixo = variacaoX==-2 && variacaoY==1;
        boolean baixoEsquerda = variacaoX==-1 && variacaoY==2;
        boolean direitaBaixo = variacaoX==2 && variacaoY==1;
        boolean baixoDireita = variacaoX==1 && variacaoY==2;
        if (!(direitaCima||cimaDireita||esquerdaCima||cimaEsquerda||esquerdaBaixo||baixoEsquerda||direitaBaixo||baixoDireita)) {
            return false;
        }
        return true;
    }
}