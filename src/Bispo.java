public class Bispo extends Peca{
    public Bispo(int posX, int posY, String cor) {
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
        if ((variacaoX==0&&variacaoY==0)||!(Math.abs(variacaoY)==Math.abs(variacaoX))) {
            return false;
        } else {
            boolean direitaCima = variacaoX>0 && variacaoY<0;
            boolean esquerdaCima = variacaoX<0 && variacaoY<0;
            boolean esquerdaBaixo = variacaoX<0 && variacaoY>0;
            boolean direitaBaixo = variacaoX>0 && variacaoY>0;
            boolean pecaNaFrente = false;
            if (direitaCima) {
                for (int i = 1; i<Math.abs(variacaoX); i++) {
                    if (tabuleiro.getPeca(getPosY()-i, (getPosX()+i))!=null) {
                        pecaNaFrente = true;
                    }
                }
            } else if (esquerdaCima) {
                for (int i = 1; i<Math.abs(variacaoX); i++) {
                    if (tabuleiro.getPeca(getPosY()-i, (getPosX()-i))!=null) {
                        pecaNaFrente = true;
                    }
                }
            } else if (esquerdaBaixo) {
                for (int i = 1; i<Math.abs(variacaoX); i++) {
                    if (tabuleiro.getPeca(getPosY()+i, (getPosX()-i))!=null) {
                        pecaNaFrente = true;
                    }
                }
            } else if (direitaBaixo) {
                for (int i = 1; i<Math.abs(variacaoX); i++) {
                    if (tabuleiro.getPeca(getPosY()+i, (getPosX()+i))!=null) {
                        pecaNaFrente = true;
                    }
                }
            } else {
                return false;
            }
            if (pecaNaFrente) {
                return false;
            }
            return true;
        }
    }
}