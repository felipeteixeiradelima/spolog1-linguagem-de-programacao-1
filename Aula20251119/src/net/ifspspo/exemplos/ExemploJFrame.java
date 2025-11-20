package net.ifspspo.exemplos;

import javax.swing.JFrame;

public class ExemploJFrame {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Minha Primeira Janela");

        janela.setSize(400,300);

        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        janela.setLayout(null);

        janela.setLocationRelativeTo(null);

        janela.setVisible(true);
    }
}
