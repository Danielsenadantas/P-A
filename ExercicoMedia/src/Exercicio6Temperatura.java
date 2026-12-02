// Importa todas as classes do pacote Swing (JFrame, JPanel, JButton, JTextField, JLabel, etc.) para criar a interface gráfica
import javax.swing.*;
// Importa todas as classes do pacote AWT (BorderLayout, GridLayout, Font, Color, etc.) para layouts, fontes e cores
import java.awt.*;

// Declara a classe pública 'Exercicio6Temperatura' que herda de 'JFrame' (representando a janela principal do programa)
public class Exercicio6Temperatura extends JFrame {
    // Declara os três campos de texto: um para entrada (Celsius) e dois para saída dos resultados (Fahrenheit e Kelvin)
    private JTextField txtCelsius, txtFahrenheit, txtKelvin;
    // Declara o botão que acionará o cálculo da conversão
    private JButton btnConverte;

    // Método construtor: configura e monta os componentes visuais da janela assim que ela é criada
    public Exercicio6Temperatura() {
        // Define o texto que aparece na barra superior da janela
        setTitle("Conversor de Temperatura");
        // Define o tamanho da janela em pixels (380 de largura por 280 de altura)
        setSize(380, 280);
        // Encerra completamente o programa quando o usuário clicar no botão 'X' da janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Centraliza a janela no meio da tela do computador
        setLocationRelativeTo(null);
        // Define o layout da janela como BorderLayout (divide em Norte, Sul, Leste, Oeste e Centro) com espaçamento de 10px
        setLayout(new BorderLayout(10, 10));

        // Cria o rótulo do título principal centralizado horizontalmente
        JLabel lblTitulo = new JLabel("Conversor de Temperatura", SwingConstants.CENTER);
        // Define a fonte do título como Arial, Negrito (BOLD) e tamanho 16
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        // Altera a cor do texto do título para azul
        lblTitulo.setForeground(Color.BLUE);
        // Adiciona uma margem interna (padding) invisível ao redor do título (15px topo, 0 esquerda, 5px base, 0 direita)
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        // Posiciona o título na região Norte (parte superior) da janela principal
        add(lblTitulo, BorderLayout.NORTH);

        // Cria o painel central ('pnlCampos') em grade de 3 linhas e 2 colunas, com espaçamento de 10px horizontal e 15px vertical
        JPanel pnlCampos = new JPanel(new GridLayout(3, 2, 10, 15));
        // Adiciona uma margem interna ao redor do painel de campos (10px topo/base e 30px esquerda/direita)
        pnlCampos.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        // Instancia o campo de entrada para Graus Celsius (editável pelo usuário)
        txtCelsius = new JTextField();
        // Instancia o campo de resultado para Fahrenheit e bloqueia a digitação manual (apenas leitura)
        txtFahrenheit = new JTextField();
        txtFahrenheit.setEditable(false);
        // Instancia o campo de resultado para Kelvin e também o torna apenas leitura
        txtKelvin = new JTextField();
        txtKelvin.setEditable(false);

        // Adiciona os rótulos e campos na grade do painel central (da esquerda para a direita, linha por linha)
        pnlCampos.add(new JLabel("Graus Celsius"));    // Linha 1, Coluna 1
        pnlCampos.add(txtCelsius);                     // Linha 1, Coluna 2
        pnlCampos.add(new JLabel("Graus Fahrenheit")); // Linha 2, Coluna 1
        pnlCampos.add(txtFahrenheit);                  // Linha 2, Coluna 2
        pnlCampos.add(new JLabel("Graus Kelvin"));     // Linha 3, Coluna 1
        pnlCampos.add(txtKelvin);                      // Linha 3, Coluna 2

        // Posiciona o painel de campos na região Centro (meio) da janela principal
        add(pnlCampos, BorderLayout.CENTER);

        // Cria um painel inferior ('pnlBotao') usando o layout padrão FlowLayout (que centraliza os itens automaticamente)
        JPanel pnlBotao = new JPanel();
        // Adiciona uma margem interna ao redor do painel do botão (5px topo, 15px base)
        pnlBotao.setBorder(BorderFactory.createEmptyBorder(5, 0, 15, 0));
        // Instancia o botão com o texto "Converte"
        btnConverte = new JButton("Converte");
        // Adiciona o botão dentro do painel inferior
        pnlBotao.add(btnConverte);
        // Posiciona o painel do botão na região Sul (parte inferior) da janela principal
        add(pnlBotao, BorderLayout.SOUTH);

        // Adiciona um "ouvinte de evento" (ActionListener) que detecta quando o botão "Converte" é clicado
        btnConverte.addActionListener(e -> {
            // Inicia um bloco 'try' para tentar realizar o cálculo e capturar possíveis erros de digitação
            try {
                // Lê o texto digitado em Celsius, troca vírgula por ponto (padrão decimal do Java) e converte para número (double)
                double celsius = Double.parseDouble(txtCelsius.getText().replace(",", "."));
                // Aplica a fórmula de conversão de Celsius para Fahrenheit: F = (C * 9/5) + 32
                double fahrenheit = (celsius * 9.0 / 5.0) + 32;
                // Aplica a fórmula de conversão de Celsius para Kelvin: K = C + 273.15
                double kelvin = celsius + 273.15;

                // Formata os dois resultados com 2 casas decimais e exibe nos respectivos campos de texto
                txtFahrenheit.setText(String.format("%.2f", fahrenheit));
                txtKelvin.setText(String.format("%.2f", kelvin));
                // Captura erro caso o usuário digite letras, símbolos ou deixe o campo de Celsius vazio
            } catch (NumberFormatException ex) {
                // Exibe uma janela pop-up de alerta pedindo uma temperatura válida
                JOptionPane.showMessageDialog(this, "Digite uma temperatura válida em Celsius.");
            }
        });
    }

    // Método principal (main): ponto de partida onde a JVM inicia a execução do programa Java
    public static void main(String[] args) {
        // Garante que a interface gráfica seja criada e exibida de forma segura na thread de eventos do Swing (EDT)
        SwingUtilities.invokeLater(() -> new Exercicio6Temperatura().setVisible(true));
    }
}
