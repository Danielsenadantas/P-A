// Importa todas as classes do pacote Swing (JFrame, JButton, JTextField, JLabel, etc.) para criar a interface gráfica
import javax.swing.*;
// Importa todas as classes do pacote AWT (GridLayout, Font, etc.) para gerenciar layouts e estilos visuais
import java.awt.*;

// Declara a classe pública 'Exercicio1Media' que herda de 'JFrame' (ou seja, a própria classe é uma janela)
public class Exercicio1Media extends JFrame {
    // Declara os quatro campos de texto onde o usuário vai digitar as notas
    private JTextField txtNota1, txtNota2, txtNota3, txtNota4;
    // Declara o botão que acionará o cálculo da média
    private JButton btnCalcular;
    // Declara o rótulo (texto fixo na tela) onde o resultado da média será exibido
    private JLabel lblResultado;

    // Método construtor da classe: é executado automaticamente quando a janela é criada
    public Exercicio1Media() {
        // Define o texto que aparece na barra de título da janela
        setTitle("Exercício 1 - Média de Notas");
        // Define o tamanho da janela em pixels (320 de largura por 260 de altura)
        setSize(320, 260);
        // Encerra completamente o programa quando o usuário clicar no botão 'X' de fechar a janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Centraliza a janela no meio da tela do computador
        setLocationRelativeTo(null);
        // Organiza a janela em uma grade de 6 linhas e 2 colunas, com espaçamento de 10px horizontal e vertical
        setLayout(new GridLayout(6, 2, 10, 10));

        // Instancia (cria na memória) cada um dos 4 campos de texto vazios
        txtNota1 = new JTextField();
        txtNota2 = new JTextField();
        txtNota3 = new JTextField();
        txtNota4 = new JTextField();
        // Cria o botão com o texto "Calcular Média"
        btnCalcular = new JButton("Calcular Média");
        // Cria o rótulo de resultado com um texto inicial padrão
        lblResultado = new JLabel("Média: --");
        // Altera a fonte do resultado para Arial, Negrito (BOLD) e tamanho 14
        lblResultado.setFont(new Font("Arial", Font.BOLD, 14));

        // Adiciona os componentes na janela seguindo a ordem da grade (da esquerda para a direita, de cima para baixo)
        add(new JLabel("  Nota 1:")); // Linha 1, Coluna 1: texto informativo
        add(txtNota1);                // Linha 1, Coluna 2: campo da Nota 1
        add(new JLabel("  Nota 2:")); // Linha 2, Coluna 1: texto informativo
        add(txtNota2);                // Linha 2, Coluna 2: campo da Nota 2
        add(new JLabel("  Nota 3:")); // Linha 3, Coluna 1: texto informativo
        add(txtNota3);                // Linha 3, Coluna 2: campo da Nota 3
        add(new JLabel("  Nota 4:")); // Linha 4, Coluna 1: texto informativo
        add(txtNota4);                // Linha 4, Coluna 2: campo da Nota 4
        add(new JLabel(""));          // Linha 5, Coluna 1: rótulo vazio para empurrar o botão para a coluna da direita
        add(btnCalcular);             // Linha 5, Coluna 2: botão de calcular
        add(new JLabel("  Resultado:")); // Linha 6, Coluna 1: texto informativo
        add(lblResultado);            // Linha 6, Coluna 2: rótulo que mostrará o valor final

        // Adiciona um "ouvinte de evento" (ActionListener) que detecta quando o botão é clicado
        btnCalcular.addActionListener(e -> {
            // Inicia um bloco 'try' para tentar executar o cálculo e capturar possíveis erros de digitação
            try {
                // Pega o texto de cada campo, troca vírgula por ponto (padrão decimal do Java) e converte para número (double)
                double n1 = Double.parseDouble(txtNota1.getText().replace(",", "."));
                double n2 = Double.parseDouble(txtNota2.getText().replace(",", "."));
                double n3 = Double.parseDouble(txtNota3.getText().replace(",", "."));
                double n4 = Double.parseDouble(txtNota4.getText().replace(",", "."));

                // Soma as quatro notas e divide por 4.0 para obter a média aritmética
                double media = (n1 + n2 + n3 + n4) / 4.0;
                // Formata o número da média para exibir exatamente 2 casas decimais e atualiza o texto do rótulo
                lblResultado.setText(String.format("%.2f", media));
                // Captura o erro caso o usuário digite letras ou deixe algum campo vazio (NumberFormatException)
            } catch (NumberFormatException ex) {
                // Exibe uma janela pop-up de alerta informando que os dados digitados são inválidos
                JOptionPane.showMessageDialog(this, "Insira apenas números válidos.");
            }
        });
    }

    // Método principal (main): ponto de partida onde a execução do programa Java começa
    public static void main(String[] args) {
        // Garante que a interface gráfica seja criada e exibida de forma segura na thread de eventos do Swing (EDT)
        SwingUtilities.invokeLater(() -> new Exercicio1Media().setVisible(true));
    }
}
