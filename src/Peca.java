public abstract class Peca {
    private boolean jaJogado;
    private int posX;
    private int posY;
    private String cor;
    private boolean isVunerable;
    public Peca(int posX, int posY, String cor) {
        this.posX = posX;
        this.posY = posY;
        this.cor = cor;
        jaJogado = false;
        this.isVunerable = false;
    }
    public boolean isVunerable() {
        return isVunerable;
    }
    public void setVunerable(boolean isVunerable) {
        this.isVunerable = isVunerable;
    }
    public boolean getJaJogado() {
        return jaJogado;
    }
    public int getPosX() {
        return posX;
    }
    public int getPosY() {
        return posY;
    }
    public String getCor() {
        return cor;
    }
    public void setPosX(int posX) {
        this.posX = posX;
    }
    public void setPosY(int posY) {
        this.posY = posY;
    }
    public String infoPosicao() {
        String pos;
        String letras = "abcdefgh";
        pos = ""+letras.charAt(posX)+(posY+1); 
        return pos;
    }
    public int corrigirPosX(String casa) {
        String letras = "abcdefgh";
        for (int i = 0; i<letras.length();i++) {
            if (letras.charAt(i)==casa.charAt(0)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Essa casa não existe");
    }
    public int corrigirPosY(String casa) {
        String num  = ""+casa.charAt(1);
        return Integer.parseInt(num)-1; 
    }
    public abstract boolean isPlayable(Tabuleiro tabuleiro, String destino);
    public void aoMover() {
        jaJogado = true;
    }
    @Override
    public String toString() {
        if (getCor().equalsIgnoreCase("white")) {
            return getClass().getSimpleName().charAt(0)+"b";
        } else {
            return getClass().getSimpleName().charAt(0)+"p";
        }
    }
}