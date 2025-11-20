package net.ifspspo.exercicios.ex1;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import net.ifspspo.exercicios.ex1.db.Handler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class JFrameAtividade extends JFrame {
    private JLabel nomeLabel;
    private JLabel idadeLabel;
    private JLabel emailLabel;
    private JLabel telefoneLabel;

    private JTextField nomeTextField;
    private JTextField idadeTextField;
    private JTextField emailTextField;
    private JTextField telefoneTextField;

    private JButton enviarButton;

    public JFrameAtividade() {
        nomeLabel = new JLabel("Nome");
        idadeLabel = new JLabel("Idade");
        emailLabel = new JLabel("Email");
        telefoneLabel = new JLabel("Telefone");
        
        nomeTextField = new JTextField();
        idadeTextField = new JTextField();
        emailTextField = new JTextField();
        telefoneTextField = new JTextField();

        enviarButton = new JButton("Salvar");

        nomeLabel.setBounds(30,30, 150, 25);
        idadeLabel.setBounds(30,95, 150, 25);
        emailLabel.setBounds(30,160, 150, 25);
        telefoneLabel.setBounds(30,225, 150, 25);

        nomeTextField.setBounds(30, 55, 300, 30);
        idadeTextField.setBounds(30, 120, 300, 30);
        emailTextField.setBounds(30, 185, 300, 30);
        telefoneTextField.setBounds(30, 250, 300, 30);

        enviarButton.setBounds(135, 290, 100, 30);

        enviarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                String resultado;

                try {
                    String nome = nomeTextField.getText();
                    int idade = Integer.parseInt(idadeTextField.getText());
                    String email = emailTextField.getText();
                    String telefone = telefoneTextField.getText();

                    resultado = Handler.inserirRegistro(nome, idade, email, telefone);
                } catch (NumberFormatException e) {
                    resultado = "Campos inválidos: " + e.getMessage();
                } catch (SQLException e) {
                    resultado = "Erro ao inserir registros: " + e.getMessage();
                }

                JOptionPane.showMessageDialog(rootPane,resultado);
            }
        });

        add(nomeLabel);
        add(nomeTextField);

        add(idadeLabel);
        add(idadeTextField);

        add(emailLabel);
        add(emailTextField);

        add(telefoneLabel);
        add(telefoneTextField);

        add(enviarButton);

        setSize(360,360);
        setTitle("Cadastro Simples");
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public JLabel getNomeLabel() {
        return nomeLabel;
    }

    public JLabel getIdadeLabel() {
        return idadeLabel;
    }

    public JLabel getEmailLabel() {
        return emailLabel;
    }

    public JLabel getTelefoneLabel() {
        return telefoneLabel;
    }

    public JTextField getNomeTextField() {
        return nomeTextField;
    }

    public JTextField getIdadeTextField() {
        return idadeTextField;
    }

    public JTextField getEmailTextField() {
        return emailTextField;
    }

    public JTextField getTelefoneTextField() {
        return telefoneTextField;
    }
    
}
