public class Dama extends Peca{
    public Dama(int posX, int posY, String cor) {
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
        boolean direitaCima = variacaoX>0 && variacaoY<0;
        boolean esquerdaCima = variacaoX<0 && variacaoY<0;
        boolean esquerdaBaixo = variacaoX<0 && variacaoY>0;
        boolean direitaBaixo = variacaoX>0 && variacaoY>0;
        boolean direita = variacaoX>0 && variacaoY==0;
        boolean esquerda = variacaoX<0 && variacaoY==0;
        boolean cima = variacaoY<0 && variacaoX==0;
        boolean baixo = variacaoY>0 && variacaoX==0;

        // teste peça na frente do destino
        if (direita) {
            for (int i = 1; i<Math.abs(variacaoX); i++) {
                if (tabuleiro.getPeca(getPosY(), (getPosX()+i))!=null) {
                    return false;
                }
            }
        } else if (cima) {
            for (int i = 1; i<Math.abs(variacaoY); i++) {
                if (tabuleiro.getPeca(getPosY()-i, (getPosX()))!=null) {
                    return false;
                }
            }
        } else if (esquerda) {
            for (int i = 1; i<Math.abs(variacaoX); i++) {
                if (tabuleiro.getPeca(getPosY(), (getPosX()-i))!=null) {
                    return false;
                }
            }
        } else if (baixo) {
            for (int i = 1; i<Math.abs(variacaoY); i++) {
                if (tabuleiro.getPeca(getPosY()+i, (getPosX()))!=null) {
                    return false;
                }
            }
        } else if (Math.abs(variacaoY)==Math.abs(variacaoX) && variacaoX!=0) { // teste diagonal
            if (direitaCima) {
                for (int i = 1; i<Math.abs(variacaoX); i++) {
                    if (tabuleiro.getPeca(getPosY()-i, (getPosX()+i))!=null) {
                        return false;
                    }
                }
            } else if (esquerdaCima) {
                for (int i = 1; i<Math.abs(variacaoX); i++) {
                    if (tabuleiro.getPeca(getPosY()-i, (getPosX()-i))!=null) {
                        return false;
                    }
                }
            } else if (esquerdaBaixo) {
                for (int i = 1; i<Math.abs(variacaoX); i++) {
                    if (tabuleiro.getPeca(getPosY()+i, (getPosX()-i))!=null) {
                        return false;
                    }
                }
            } else if (direitaBaixo) {
                for (int i = 1; i<Math.abs(variacaoX); i++) {
                    if (tabuleiro.getPeca(getPosY()+i, (getPosX()+i))!=null) {
                        return false;
                    }
                }
            }
        } else {
            return false;
        }

        // teste destino possui peça de mesma cor
        if (tabuleiro.getPeca(destY, destX)!=null && tabuleiro.getPeca(destY, destX).getCor().equalsIgnoreCase(getCor())) {
            return false;
        }
        return true;
    }
}