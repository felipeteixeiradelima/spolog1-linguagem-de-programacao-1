package net.ifspspo.exercicios.ex2;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import net.ifspspo.exercicios.ex2.db.Handler;
import net.ifspspo.exercicios.ex2.db.models.Jogo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class JFrameAtividade extends JFrame {
    private JLabel nomeLabel;
    private JLabel desenvolvedorLabel;
    private JLabel plataformaLabel;
    private JLabel copiasVendidasLabel;

    private JTextField nomeTextField;
    private JTextField desenvolvedorTextField;
    private JTextField plataformaTextField;
    private JTextField copiasVendidasTextField;

    private JButton enviarButton;

    public JFrameAtividade() {
        nomeLabel = new JLabel("Nome do Jogo");
        desenvolvedorLabel = new JLabel("Desenvolvedor do Jogo");
        plataformaLabel = new JLabel("Plataforma do Jogo");
        copiasVendidasLabel = new JLabel("Quantidade de Cópias Vendidas");
        
        nomeTextField = new JTextField();
        desenvolvedorTextField = new JTextField();
        plataformaTextField = new JTextField();
        copiasVendidasTextField = new JTextField();

        enviarButton = new JButton("Salvar");

        nomeLabel.setBounds(30,30, 150, 25);
        desenvolvedorLabel.setBounds(30,95, 150, 25);
        plataformaLabel.setBounds(30,160, 150, 25);
        copiasVendidasLabel.setBounds(30,225, 200, 25);

        nomeTextField.setBounds(30, 55, 300, 30);
        desenvolvedorTextField.setBounds(30, 120, 300, 30);
        plataformaTextField.setBounds(30, 185, 300, 30);
        copiasVendidasTextField.setBounds(30, 250, 300, 30);

        enviarButton.setBounds(135, 290, 100, 30);

        enviarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                String resultado;
                try {
                    Jogo jogo = new Jogo(
                        nomeTextField.getText(),
                        desenvolvedorTextField.getText(),
                        plataformaTextField.getText(),
                        Integer.parseInt(copiasVendidasTextField.getText())
                    );

                    resultado = Handler.inserirRegistro(jogo);
                } catch (SQLException e) {
                    resultado = "Erro ao inserir registros: " + e.getMessage();
                } catch (Exception e) {
                    resultado = "Erro " + e.getMessage();
                }

                JOptionPane.showMessageDialog(rootPane,resultado);
            }
        });

        add(nomeLabel);
        add(nomeTextField);

        add(desenvolvedorLabel);
        add(desenvolvedorTextField);

        add(plataformaLabel);
        add(plataformaTextField);

        add(copiasVendidasLabel);
        add(copiasVendidasTextField);

        add(enviarButton);

        setSize(360,360);
        setTitle("Cadastro de Jogos");
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public JLabel getNomeLabel() {
        return nomeLabel;
    }

    public JLabel getIdadeLabel() {
        return desenvolvedorLabel;
    }

    public JLabel getEmailLabel() {
        return plataformaLabel;
    }

    public JLabel getTelefoneLabel() {
        return copiasVendidasLabel;
    }

    public JTextField getNomeTextField() {
        return nomeTextField;
    }

    public JTextField getIdadeTextField() {
        return desenvolvedorTextField;
    }

    public JTextField getEmailTextField() {
        return plataformaTextField;
    }

    public JTextField getTelefoneTextField() {
        return copiasVendidasTextField;
    }
    
}
