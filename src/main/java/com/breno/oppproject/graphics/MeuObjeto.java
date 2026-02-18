package com.breno.oppproject.graphics;

import java.awt.Graphics;

public abstract class MeuObjeto {
    protected int x;
    protected int y;
    protected int altura;
    protected int largura;

    public MeuObjeto(int x, int y, int altura, int largura) {
        this.x = x;
        this.y = y;
        this.altura = altura;
        this.largura = largura;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getAltura() { return altura; }
    public int getLargura() { return largura; }

    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setAltura(int altura) { this.altura = altura; }
    public void setLargura(int largura) { this.largura = largura; }

    public abstract void desenha(Graphics g);
}
