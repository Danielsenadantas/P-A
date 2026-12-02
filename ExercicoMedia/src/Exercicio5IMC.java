// Importa todas as classes do pacote Swing (JFrame, JButton, JTextField, JLabel, etc.) para criar a interface gráfica
import javax.swing.*;
// Importa todas as classes do pacote AWT (GridLayout, Font, etc.) para gerenciar o layout e estilos visuais
import java.awt.*;

// Declara a classe pública 'Exercicio5IMC' que herda de 'JFrame' (representando a janela principal do programa)
public class Exercicio5IMC extends JFrame {
    // Declara os dois campos de texto onde o usuário informará o peso e a altura
    private JTextField txtPeso, txtAltura;
    // Declara o botão que acionará o cálculo do IMC
    private JButton btnCalcular;
    // Declara o rótulo (texto) onde o valor do IMC e a situação serão exibidos
    private JLabel lblResultado;

    // Método construtor: configura e monta os componentes da janela assim que ela é instanciada
    public Exercicio5IMC() {
        // Define o texto que aparece na barra superior da janela
        setTitle("Exercício 5 - Calculadora de IMC");
        // Define o tamanho da janela em pixels (400 de largura por 220 de altura)
        setSize(400, 220);
        // Encerra completamente o programa quando o usuário clicar no botão 'X' de fechar a janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Centraliza a janela no meio da tela do computador
        setLocationRelativeTo(null);
        // Organiza a janela em uma grade de 4 linhas e 2 colunas, com espaçamento de 10px horizontal e vertical
        setLayout(new GridLayout(4, 2, 10, 10));

        // Instancia (cria na memória) os campos de texto vazios para peso e altura
        txtPeso = new JTextField();
        txtAltura = new JTextField();
        // Instancia o botão com o texto "Calcular IMC"
        btnCalcular = new JButton("Calcular IMC");
        // Instancia o rótulo de resposta com o texto inicial "--"
        lblResultado = new JLabel("--");
        // Altera a fonte do resultado para Arial, Negrito (BOLD) e tamanho 12
        lblResultado.setFont(new Font("Arial", Font.BOLD, 12));

        // Adiciona os componentes na grade da janela (da esquerda para a direita, linha por linha)
        add(new JLabel("  Peso (kg):"));   // Linha 1, Coluna 1: texto informativo
        add(txtPeso);                        // Linha 1, Coluna 2: campo do peso
        add(new JLabel("  Altura (m):"));  // Linha 2, Coluna 1: texto informativo
        add(txtAltura);                      // Linha 2, Coluna 2: campo da altura
        add(new JLabel(""));                 // Linha 3, Coluna 1: rótulo vazio para empurrar o botão para a coluna da direita
        add(btnCalcular);                    // Linha 3, Coluna 2: botão de calcular
        add(new JLabel("  Situação:"));    // Linha 4, Coluna 1: texto informativo
        add(lblResultado);                   // Linha 4, Coluna 2: rótulo que mostrará o resultado final

        // Adiciona um "ouvinte de evento" (ActionListener) que detecta quando o botão "Calcular IMC" é clicado
        btnCalcular.addActionListener(e -> {
            // Inicia um bloco 'try' para tentar realizar o cálculo e capturar possíveis erros de digitação
            try {
                // Lê o texto dos campos, troca vírgula por ponto (padrão decimal do Java) e converte para número (double)
                double peso = Double.parseDouble(txtPeso.getText().replace(",", "."));
                double altura = Double.parseDouble(txtAltura.getText().replace(",", "."));

                // Valida se o usuário digitou zero ou valores negativos (o que causaria divisão por zero ou resultado inválido)
                if (altura <= 0 || peso <= 0) {
                    // Exibe um alerta em pop-up pedindo valores positivos
                    JOptionPane.showMessageDialog(this, "Peso e altura devem ser maiores que zero.");
                    // Interrompe a execução do método imediatamente
                    return;
                }

                // Calcula o Índice de Massa Corporal dividindo o peso pelo quadrado da altura
                double imc = peso / (altura * altura);
                // Declara a variável de texto que armazenará a classificação do IMC
                String situacao;

                // Verifica a faixa do IMC calculado e atribui a descrição correspondente
                if (imc < 18.5) {
                    situacao = "Abaixo do Peso";
                } else if (imc <= 24.99) {
                    situacao = "Peso ideal";
                } else {
                    situacao = "Acima do peso ideal";
                }

                // Formata a saída com o IMC (2 casas decimais) seguido da situação e atualiza o rótulo na tela
                lblResultado.setText(String.format("IMC: %.2f - %s", imc, situacao));
                // Captura erro caso o usuário digite letras, símbolos ou deixe algum campo em branco
            } catch (NumberFormatException ex) {
                // Exibe uma janela pop-up de alerta informando sobre o erro de entrada
                JOptionPane.showMessageDialog(this, "Digite valores válidos para peso e altura.");
            }
        });
    }

    // Método principal (main): ponto de partida onde a JVM inicia a execução do programa Java
    public static void main(String[] args) {
        // Garante que a interface gráfica seja criada e exibida de forma segura na thread de eventos do Swing (EDT)
        SwingUtilities.invokeLater(() -> new Exercicio5IMC().setVisible(true));
    }
}
