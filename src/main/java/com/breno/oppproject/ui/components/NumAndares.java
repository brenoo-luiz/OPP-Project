package com.breno.oppproject.ui.components;
import com.breno.oppproject.graphics.MeuObjeto;
import java.awt.*;

public class NumAndares extends MeuObjeto {

    private String[] andares = {"10", "9", "8", "7", "6", "5", "4", "3", "2", "1"};
    private int posicaoInicialX = 105;
    private int posicaoInicialY = 30;
    private int espacoEntreAndares = 90;

    public NumAndares(int x, int y, int altura, int largura) {
        super(x, y, altura, largura);
    }
    
    public void desenha(Graphics g) {
        g.setFont(new Font("Serif", Font.BOLD, 15));
        g.setColor(Color.BLACK);

        int y = posicaoInicialY;
        for (String andar : andares) {
            g.drawString(andar, posicaoInicialX, y);
            y += espacoEntreAndares;
        }
    }
    
}
