// Importa todas as classes do pacote Swing (JFrame, JPanel, JButton, JTextField, JLabel, etc.) para a interface gráfica
import javax.swing.*;
// Importa todas as classes do pacote AWT (GridLayout, GridBagLayout, Font, etc.) para layouts e estilização
import java.awt.*;

// Declara a classe pública 'Exercicio4Triangulo' que herda de 'JFrame' (representando a janela principal do programa)
public class Exercicio4Triangulo extends JFrame {
    // Declara os três campos de texto onde o usuário digitará as medidas dos lados do triângulo
    private JTextField txtLado1, txtLado2, txtLado3;
    // Declara o botão que executará a verificação do tipo de triângulo
    private JButton btnVerificar;
    // Declara o rótulo que exibirá a classificação final na tela
    private JLabel lblResultado;

    // Método construtor: configura e monta toda a estrutura visual da janela ao iniciar
    public Exercicio4Triangulo() {
        // Define o texto da barra superior da janela
        setTitle("Exercício 4 - Tipo de Triângulo");
        // Define o tamanho da janela em pixels (400 de largura por 220 de altura)
        setSize(400, 220);
        // Encerra o programa completamente ao clicar no botão 'X' da janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Centraliza a janela no meio da tela do computador
        setLocationRelativeTo(null);
        // Divide a janela principal em 1 linha e 2 colunas (lado esquerdo e lado direito) com espaçamento de 10px
        setLayout(new GridLayout(1, 2, 10, 10));

        // Cria o painel esquerdo ('pnlEsquerdo') com grade de 4 linhas e 2 colunas, com espaçamento de 5px horizontal e 10px vertical
        JPanel pnlEsquerdo = new JPanel(new GridLayout(4, 2, 5, 10));
        // Adiciona uma margem interna (padding) invisível ao redor do painel esquerdo (15px topo/esquerda/base e 5px direita)
        pnlEsquerdo.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 5));

        // Instancia os três campos de texto vazios para os lados
        txtLado1 = new JTextField();
        txtLado2 = new JTextField();
        txtLado3 = new JTextField();
        // Instancia o botão com o texto "Verificar Tipo"
        btnVerificar = new JButton("Verificar Tipo");

        // Adiciona os rótulos e campos na grade do painel esquerdo (da esquerda para a direita, linha por linha)
        pnlEsquerdo.add(new JLabel("Lado 1:")); // Linha 1, Coluna 1
        pnlEsquerdo.add(txtLado1);              // Linha 1, Coluna 2
        pnlEsquerdo.add(new JLabel("Lado 2:")); // Linha 2, Coluna 1
        pnlEsquerdo.add(txtLado2);              // Linha 2, Coluna 2
        pnlEsquerdo.add(new JLabel("Lado 3:")); // Linha 3, Coluna 1
        pnlEsquerdo.add(txtLado3);              // Linha 3, Coluna 2
        pnlEsquerdo.add(new JLabel(""));        // Linha 4, Coluna 1: espaço vazio para empurrar o botão para a direita
        pnlEsquerdo.add(btnVerificar);          // Linha 4, Coluna 2

        // Cria o painel direito ('pnlDireito') usando GridBagLayout, que centraliza automaticamente o componente filho no meio do painel
        JPanel pnlDireito = new JPanel(new GridBagLayout());
        // Instancia o rótulo de resultado com uma mensagem inicial
        lblResultado = new JLabel("Aguardando dados...");
        // Define a fonte do resultado como Arial, Negrito (BOLD) e tamanho 13
        lblResultado.setFont(new Font("Arial", Font.BOLD, 13));
        // Adiciona o rótulo ao painel direito (ficará perfeitamente centralizado vertical e horizontalmente)
        pnlDireito.add(lblResultado);

        // Adiciona os dois painéis na janela principal (coluna 1 à esquerda e coluna 2 à direita)
        add(pnlEsquerdo);
        add(pnlDireito);

        // Adiciona um "ouvinte de evento" (ActionListener) para executar a lógica quando o botão for clicado
        btnVerificar.addActionListener(e -> {
            // Inicia um bloco 'try' para tentar ler e calcular sem travar o programa caso haja erro de digitação
            try {
                // Lê o texto dos campos, substitui vírgula por ponto e converte para número decimal (double)
                double l1 = Double.parseDouble(txtLado1.getText().replace(",", "."));
                double l2 = Double.parseDouble(txtLado2.getText().replace(",", "."));
                double l3 = Double.parseDouble(txtLado3.getText().replace(",", "."));

                // Verifica a condição de existência de um triângulo: a soma de quaisquer dois lados deve ser sempre maior que o terceiro
                if (l1 + l2 > l3 && l1 + l3 > l2 && l2 + l3 > l1) {
                    // Se os três lados forem iguais entre si, classifica como Equilátero
                    if (l1 == l2 && l2 == l3) {
                        lblResultado.setText("Triângulo Equilátero");
                        // Senão, se pelo menos dois lados forem iguais entre si, classifica como Isósceles
                    } else if (l1 == l2 || l1 == l3 || l2 == l3) {
                        lblResultado.setText("Triângulo Isósceles");
                        // Caso contrário (todos os lados diferentes), classifica como Escaleno
                    } else {
                        lblResultado.setText("Triângulo Escaleno");
                    }
                    // Caso a condição matemática de existência falhe (ex: lados 1, 2 e 10, ou valores negativos/zero)
                } else {
                    lblResultado.setText("Não forma um triângulo");
                }
                // Captura erro caso o usuário digite letras, símbolos ou deixe algum campo em branco
            } catch (NumberFormatException ex) {
                // Exibe uma janela pop-up de alerta informando sobre o erro
                JOptionPane.showMessageDialog(this, "Insira medidas numéricas válidas.");
            }
        });
    }

    // Método principal (main): ponto de partida onde a JVM inicia a execução do programa Java
    public static void main(String[] args) {
        // Garante que a interface gráfica seja criada e exibida de forma segura na thread de eventos do Swing (EDT)
        SwingUtilities.invokeLater(() -> new Exercicio4Triangulo().setVisible(true));
    }
}
