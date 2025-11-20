package net.ifspspo.exemplos;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class ExemploJButton {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Janela com Botão");

        janela.setSize(300,200);

        janela.setLayout(null);

        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        janela.setLocationRelativeTo(null);

        JButton botao = new JButton("Clique aqui");

        botao.setBounds(80,60,120,30);

        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                JOptionPane.showMessageDialog(janela, "Você clicou no botão!");
            }
        });

        janela.add(botao);

        janela.setVisible(true);
    }
}
