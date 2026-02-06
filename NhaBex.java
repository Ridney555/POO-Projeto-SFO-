package sfo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NhaBex extends JFrame {
    private Banco banco;

    public NhaBex() {
        //configuracoes da janela inicial
        setTitle("Nha Bex Baixa Qualidade");
        setSize(800, 600);
        setLocationRelativeTo(null);        //centralizacao da janela
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //so inicia quando clica no bota banco
        banco = new Banco("Caixa Economica", "A Ilha");

        // Painel para o botão Login
        JPanel loginPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fazerLogin();
            }
        });

        //faz com que o botao login fique na lado superio direito da janela inicial
        loginPanel.add(loginButton);
        add(loginPanel, BorderLayout.NORTH);

        //crie o botao bancao e a sua acao 
        JButton bancoButton = criarBotao("Banco");
        bancoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirJanelaBanco();
            }
        });

        //painel para o botao banco ficar centralizado na janela inicial
        JPanel bancoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bancoPanel.add(bancoButton);
        add(bancoPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private JButton criarBotao(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(200, 100));       //tamanho do botao 
        button.setFont(new Font("Arial", Font.BOLD, 20));   //difine e aumenta a fonte do texto
        button.setForeground(Color.BLACK);      //difine a cor da fnte do texto
        button.setFocusPainted(false); // remove a borda de foco

        return button;
    }

    //metodo paara difinir a funcionalidade do botao login
    private void fazerLogin() {
        String nome = JOptionPane.showInputDialog(this, "Digite o seu nome:");
        if (nome == null || nome.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome inválido! Tente novamente.");
        } else {
            JOptionPane.showMessageDialog(this, "Bem-vindo " + nome);
        }
    }

    private void abrirJanelaBanco() {
        JFrame bancoFrame = new JFrame("Bancos");
        bancoFrame.setSize(800, 600);
        bancoFrame.setLocationRelativeTo(null);         //centralizacao da janela
        bancoFrame.setLayout(new FlowLayout());

        JButton bancoButton = criarBotao(banco.getNome());
        bancoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirJanelaIlhas();
            }
        });

        //centraliza o botão do banco na janela inicial
        JPanel bancoButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bancoButtonPanel.add(bancoButton);
        bancoFrame.add(bancoButtonPanel);

        bancoFrame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        bancoFrame.setVisible(true);
    }

    private void abrirJanelaIlhas() {
        JFrame ilhasFrame = new JFrame("Ilhas");
        ilhasFrame.setSize(800, 600);
        ilhasFrame.setLocationRelativeTo(null);         //centralizacoo da janela
        ilhasFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.insets = new Insets(5, 5, 5, 5);    //espaco que fica entre os botoes das ilhas 

        String[] ilhas = {"Santo Antão", "São Vicente", "Santa Luzia", "São Nicolau",
                "Sal", "Boa Vista", "Maio", "Santiago", "Fogo", "Brava"};

        int row = 0;
        for (int i = 0; i < ilhas.length; i++) {
            final int index = i;            //vai criar uma variavel final para usar no ActionListener
            JButton ilhaButton = criarBotao(ilhas[i]);
            ilhaButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (ilhas[index].equals("Santiago")) {
                        abrirJanelaZonas();
                    } else {
                        JOptionPane.showMessageDialog(ilhasFrame, "Você escolheu a ilha: " + ilhas[index]);
                    }
                }
            });

            gbc.gridx = i % 4;          //coloca os 4 botoes por linha
            gbc.gridy = row;
            ilhasFrame.add(ilhaButton, gbc);

            if (i % 4 == 3) {           //verifica se compoletou uma linha
                row++;
            }
        }

        ilhasFrame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        ilhasFrame.setVisible(true);
    }

    private void abrirJanelaZonas() {
        JFrame zonasFrame = new JFrame("Zonas da ilha Santiago");
        zonasFrame.setSize(800, 600);
        zonasFrame.setLocationRelativeTo(null);         //centralizacao da janela
        zonasFrame.setLayout(new GridBagLayout()); 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.insets = new Insets(5, 5, 5, 5);        //espaco entre os botoes das zonas

        // Botões das zonas
        String[] zonas = {"Achada Santo Antonio", "Palmarejo", "Fazenda", "São Felipe"};

        for (int i = 0; i < zonas.length; i++) {
            final int index = i;            //vai criar uma variavel final para usar no ActionListener
            JButton zonaButton = criarBotao(zonas[i]);
            zonaButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    gerarSenha();
                    JOptionPane.showMessageDialog(zonasFrame, "Você escolheu a zona: " + zonas[index]);
                }
            });

            gbc.gridx = i % 2;      //coloca 2 botoes por linha
            gbc.gridy = i / 2;          //controla a linha
            zonasFrame.add(zonaButton, gbc);
        }

        zonasFrame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        zonasFrame.setVisible(true);
    }

    private void gerarSenha() {
        int idSenha = banco.getFila().size() + 1;           //id da senha baseado no tamanho da fila
        Senha senha = new Senha(idSenha, "preferencial");
        senha.gerarSenha(banco);        //vai gerar e adicionar uma senha na fila
    }

    public static void main(String[] args) {
        new NhaBex();
    }
}