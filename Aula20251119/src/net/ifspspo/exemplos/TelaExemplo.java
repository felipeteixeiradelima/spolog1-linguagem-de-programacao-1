package net.ifspspo.exemplos;

import javax.swing.*;           // Biblioteca Swing
import java.awt.event.*;        // Para eventos (ActionListener)

public class TelaExemplo {
    public static void main(String[] args) {

        // ----- CRIAÇÃO DA JANELA -----
        JFrame janela = new JFrame("Exemplo GUI");
        janela.setSize(400, 250);                         // Tamanho da janela
        janela.setLayout(null);                           // Layout manual
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ----- LABEL -----
        JLabel label = new JLabel("Digite seu nome:");
        label.setBounds(20, 20, 200, 25);                  // Posição e tamanho

        // ----- CAMPO DE TEXTO -----
        JTextField campo = new JTextField();
        campo.setBounds(20, 50, 200, 30);                 // Posição e tamanho

        // ----- BOTÃO -----
        JButton botao = new JButton("Enviar");
        botao.setBounds(20, 100, 100, 30);                // Posição e tamanho

        // ----- LABEL DE RESULTADO -----
        JLabel resultado = new JLabel("");
        resultado.setBounds(20, 140, 300, 25);            // Onde o texto aparecerá

        // ----- EVENTO DO BOTÃO -----
        botao.addActionListener(new ActionListener() {    // Adiciona evento de clique
            public void actionPerformed(ActionEvent e) {  
                String nome = campo.getText();            // Lê o texto do campo
                resultado.setText("Olá, " + nome + "!");  // Atualiza label
            }
        });

        // ----- ADICIONAR COMPONENTES -----
        janela.add(label);
        janela.add(campo);
        janela.add(botao);
        janela.add(resultado);

        // ----- MOSTRAR A JANELA -----
        janela.setVisible(true);
    }
}
