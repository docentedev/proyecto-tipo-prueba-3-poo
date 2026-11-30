package com.duoc.gamestore.model;

public class JuegoPlay5 extends Juego{
    private boolean fisicoSinFisico;
    public JuegoPlay5(long id, String titulo, double nota, boolean fisicoSinFisico) {
        super(id, titulo, nota);
        this.setFisicoSinFisico(fisicoSinFisico);
    }

    @Override
    public String toString() {
        return "JuegoPlay5{" +
                "fisicoSinFisico=" + fisicoSinFisico +
                '}' + super.toString();
    }

    public boolean isFisicoSinFisico() {
        return fisicoSinFisico;
    }

    public void setFisicoSinFisico(boolean fisicoSinFisico) {
        this.fisicoSinFisico = fisicoSinFisico;
    }
}
