package com.duoc.gamestore.model;

public class JuegoSwitch2 extends Juego {
    private boolean esGameCard;

    public JuegoSwitch2(long id, String titulo, double nota, boolean esGameCard) {
        super(id, titulo, nota);
        this.setEsGameCard(esGameCard);
    }

    @Override
    public String toString() {
        return "JuegoSwitch2{" +
                "esGameCard=" + esGameCard +
                '}' + super.toString();
    }

    public boolean isEsGameCard() {
        return esGameCard;
    }

    public void setEsGameCard(boolean esGameCard) {
        this.esGameCard = esGameCard;
    }
}
