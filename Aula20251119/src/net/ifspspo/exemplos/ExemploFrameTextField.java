package net.ifspspo.exemplos;

import javax.swing.JFrame;
import javax.swing.JTextField;

public class ExemploFrameTextField {
    public static void main(String[] args) {

        JFrame janela = new JFrame("Janela com Caixa de Texto");

        janela.setSize(350, 200);

        janela.setLayout(null);

        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        janela.setLocationRelativeTo(null);

        JTextField campo = new JTextField();

        campo.setBounds(40, 60, 250, 30);

        janela.add(campo);

        janela.setVisible(true);
    }
}
