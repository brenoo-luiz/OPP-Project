package com.breno.oppproject.app;

import com.breno.oppproject.controller.MovimentaElevador;
import com.breno.oppproject.graphics.shapes.Retangulo;
import com.breno.oppproject.model.Elevador;
import com.breno.oppproject.ui.MeuPanel;
import com.breno.oppproject.ui.components.DirecaoTriangulo;
import com.breno.oppproject.ui.components.NumAndares;
import com.breno.oppproject.ui.components.PintaAndar;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.concurrent.LinkedBlockingQueue;

public class Principal {
    private static Elevador elevador;
    public static LinkedBlockingQueue<Integer> filaDeAndares;
    private static DirecaoTriangulo[] triCima, triBaixo;
    private static PintaAndar[] botoesAndares;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame janela = new JFrame();
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setSize(750, 968);

            MeuPanel painel = new MeuPanel();
            janela.add(painel);

            inicializarComponentes(painel);

            janela.setVisible(true);
        });
    }

    private static void inicializarComponentes(MeuPanel painel) {

        painel.getLista().add(new Retangulo(90, 0, 910, 100));
        painel.getLista().add(new Retangulo(350, 0, 910, 1));
        for (int i = 0; i < 10; i++) {
            painel.getLista().add(new Retangulo(500, 820 - (i * 90), 80, 80));
        }

        botoesAndares = new PintaAndar[10];
        for (int i = 0; i < 10; i++) {
            botoesAndares[i] = new PintaAndar(100, 820 - (i * 90), 80, 80);
            painel.getLista().add(botoesAndares[i]);
        }

        painel.getLista().add(new NumAndares(0, 0, 0, 0));

        elevador = new Elevador(500, 0, 80, 80);
        painel.getLista().add(elevador);

        triCima = new DirecaoTriangulo[10];
        triBaixo = new DirecaoTriangulo[10];
        for (int i = 0; i < 10; i++) {
            int y = 880 - (i * 90);
            triCima[i] = new DirecaoTriangulo(132, y - 20, 15, 15, true);
            triBaixo[i] = new DirecaoTriangulo(132, y, 15, 15, false);
            painel.getLista().add(triCima[i]);
            painel.getLista().add(triBaixo[i]);
        }

        filaDeAndares = new LinkedBlockingQueue<>();

        painel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                atualizaFila(e.getX(), e.getY());
            }
        });

        painel.setFocusable(true);
        painel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char keyChar = e.getKeyChar();
                if (Character.isDigit(keyChar)) {
                    int andar = Character.getNumericValue(keyChar);
                    if (andar >= 1 && andar <= 10) {
                        filaDeAndares.offer(andar);
                        atualizaBotaoAndar(andar - 1, true);
                        painel.repaint();
                    }
                }
            }
        });

        MovimentaElevador movimentaElevador =
                new MovimentaElevador(elevador, filaDeAndares, triCima, triBaixo, botoesAndares);

        movimentaElevador.movimentaElevador(painel);
    }

    private static void atualizaFila(int x, int y) {
        for (PintaAndar botao : botoesAndares) {
            int bx = botao.getX();
            int by = botao.getY();
            int bw = botao.getLargura();
            int bh = botao.getAltura();

            if (x >= bx && x <= bx + bw &&
                y >= by && y <= by + bh) {

                int andar = (820 - by) / 90 + 1;
                filaDeAndares.offer(andar);
                atualizaBotaoAndar(andar - 1, true);
                break;
            }
        }
    }

    private static void atualizaBotaoAndar(int indice, boolean pintado) {
        if (indice >= 0 && indice < botoesAndares.length) {
            botoesAndares[indice].setPintado(pintado);
        }
    }
}
