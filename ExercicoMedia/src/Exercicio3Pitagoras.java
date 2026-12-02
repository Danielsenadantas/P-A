// Importa todas as classes do pacote Swing (JFrame, JButton, JTextField, JLabel, etc.) para criar a interface gráfica
import javax.swing.*;
// Importa todas as classes do pacote AWT (GridLayout, Font, etc.) para gerenciar o layout e fontes
import java.awt.*;

// Declara a classe pública 'Exercicio3Pitagoras' que herda de 'JFrame' (transformando a classe na janela principal)
public class Exercicio3Pitagoras extends JFrame {
    // Declara os dois campos de texto onde o usuário informará os valores dos catetos a e b
    private JTextField txtCatetoA, txtCatetoB;
    // Declara o botão que acionará o cálculo da hipotenusa
    private JButton btnCalcular;
    // Declara o rótulo (texto) onde o resultado final da hipotenusa será exibido
    private JLabel lblHipotenusa;

    // Método construtor: executado automaticamente para configurar e montar a janela quando o programa inicia
    public Exercicio3Pitagoras() {
        // Define o texto que aparece na barra de título da janela
        setTitle("Exercício 3 - Teorema de Pitágoras");
        // Define o tamanho da janela em pixels (320 de largura por 220 de altura)
        setSize(320, 220);
        // Encerra completamente a aplicação quando o usuário clicar no botão 'X' da janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Centraliza a janela no meio da tela do computador
        setLocationRelativeTo(null);
        // Organiza a janela em uma grade de 4 linhas e 2 colunas, com espaçamento de 10px horizontal e vertical
        setLayout(new GridLayout(4, 2, 10, 10));

        // Instancia (cria na memória) os campos de texto vazios para os catetos
        txtCatetoA = new JTextField();
        txtCatetoB = new JTextField();
        // Instancia o botão com o texto "Calcular"
        btnCalcular = new JButton("Calcular");
        // Instancia o rótulo de resposta com o texto inicial padrão "--"
        lblHipotenusa = new JLabel("--");
        // Altera a fonte do resultado para Arial, Negrito (BOLD) e tamanho 14
        lblHipotenusa.setFont(new Font("Arial", Font.BOLD, 14));

        // Adiciona os componentes na grade da janela (da esquerda para a direita, linha por linha)
        add(new JLabel("  Cateto a:"));       // Linha 1, Coluna 1: texto informativo
        add(txtCatetoA);                      // Linha 1, Coluna 2: campo do cateto a
        add(new JLabel("  Cateto b:"));       // Linha 2, Coluna 1: texto informativo
        add(txtCatetoB);                      // Linha 2, Coluna 2: campo do cateto b
        add(new JLabel(""));                  // Linha 3, Coluna 1: rótulo vazio para empurrar o botão para a coluna da direita
        add(btnCalcular);                     // Linha 3, Coluna 2: botão de calcular
        add(new JLabel("  Hipotenusa (c):")); // Linha 4, Coluna 1: texto informativo
        add(lblHipotenusa);                   // Linha 4, Coluna 2: rótulo que mostrará o valor calculado

        // Adiciona um "ouvinte de evento" (ActionListener) que detecta o clique no botão "Calcular"
        btnCalcular.addActionListener(e -> {
            // Inicia um bloco 'try' para tentar realizar o cálculo e capturar possíveis erros de digitação
            try {
                // Lê o texto dos campos, troca vírgula por ponto (padrão decimal do Java) e converte para número (double)
                double a = Double.parseDouble(txtCatetoA.getText().replace(",", "."));
                double b = Double.parseDouble(txtCatetoB.getText().replace(",", "."));

                // Aplica a fórmula c = √(a² + b²) usando Math.pow() para elevar ao quadrado e Math.sqrt() para a raiz quadrada
                double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
                // Formata o resultado para exibir exatamente 2 casas decimais e atualiza o texto do rótulo
                lblHipotenusa.setText(String.format("%.2f", c));
                // Captura o erro caso o usuário digite letras, símbolos ou deixe algum campo em branco
            } catch (NumberFormatException ex) {
                // Exibe uma janela pop-up de alerta pedindo números válidos
                JOptionPane.showMessageDialog(this, "Digite números válidos para os catetos.");
            }
        });
    }

    // Método principal (main): ponto de partida onde a execução do programa Java começa
    public static void main(String[] args) {
        // Garante que a interface gráfica seja criada e exibida de forma segura na thread de eventos do Swing (EDT)
        SwingUtilities.invokeLater(() -> new Exercicio3Pitagoras().setVisible(true));
    }
}
