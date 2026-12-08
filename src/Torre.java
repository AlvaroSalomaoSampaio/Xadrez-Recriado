public class Torre extends Peca{
    private boolean jaJogado;
    public Torre(int posX, int posY, String cor) {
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
        if (!((variacaoX==0 && variacaoY!=0)||(variacaoY==0 && variacaoX!=0))) {
            return false;
        } else {
            boolean direita = variacaoX>0 && variacaoY==0;
            boolean esquerda = variacaoX<0 && variacaoY==0;
            boolean cima = variacaoY<0 && variacaoX==0;
            boolean baixo = variacaoY>0 && variacaoX==0;
            boolean pecaNaFrente = false;
            if (direita) {
                for (int i = 1; i<Math.abs(variacaoX); i++) {
                    if (tabuleiro.getPeca(getPosY(), (getPosX()+i))!=null) {
                        pecaNaFrente = true;
                    }
                }
            } else if (cima) {
                for (int i = 1; i<Math.abs(variacaoY); i++) {
                    if (tabuleiro.getPeca(getPosY()-i, (getPosX()))!=null) {
                        pecaNaFrente = true;
                    }
                }
            } else if (esquerda) {
                for (int i = 1; i<Math.abs(variacaoX); i++) {
                    if (tabuleiro.getPeca(getPosY(), (getPosX()-i))!=null) {
                        pecaNaFrente = true;
                    }
                }
            } else if (baixo) {
                for (int i = 1; i<Math.abs(variacaoY); i++) {
                    if (tabuleiro.getPeca(getPosY()+i, (getPosX()))!=null) {
                        pecaNaFrente = true;
                    }
                }
            } else {
                return false;
            }
            if (tabuleiro.getPeca(destY, destX)!=null && tabuleiro.getPeca(destY, destX).getCor().equalsIgnoreCase(getCor())) {
                return false;
            }
            if (pecaNaFrente) {
                return false;
            }
            return true;
        }
    }
}