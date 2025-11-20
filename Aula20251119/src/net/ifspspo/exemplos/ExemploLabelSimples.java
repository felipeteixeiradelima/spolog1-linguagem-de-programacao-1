package net.ifspspo.exemplos;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class ExemploLabelSimples {
    public static void main(String[] args) {
        
        JFrame janela = new JFrame("Exemplo JLabel");
        janela.setSize(300, 200);
        janela.setLayout(null);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);

        JLabel label = new JLabel("Olá, eu sou um JLabel!");
        label.setBounds(40, 60, 200, 30);

        label.setForeground(Color.BLUE);
        label.setFont(new Font("Arial", Font.BOLD, 14));
    }
}
