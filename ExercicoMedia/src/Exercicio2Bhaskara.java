// Importa todas as classes do pacote Swing (JFrame, JPanel, JButton, JTextField, JLabel, etc.) para a interface gráfica
import javax.swing.*;
// Importa todas as classes do pacote AWT (BorderLayout, GridLayout, Font, etc.) para layouts e estilização
import java.awt.*;

// Declara a classe pública 'Exercicio2Bhaskara' que herda de 'JFrame' (representa a janela principal do programa)
public class Exercicio2Bhaskara extends JFrame {
    // Declara os campos de texto: três para entrada (a, b, c) e dois para saída dos resultados (x1, x2)
    private JTextField txtA, txtB, txtC, txtX1, txtX2;
    // Declara o botão que executará o cálculo da equação
    private JButton btnCalcular;

    // Método construtor: configura e monta todos os componentes da janela ao iniciá-la
    public Exercicio2Bhaskara() {
        // Define o texto da barra superior da janela
        setTitle("Fórmula de Bhaskara");
        // Define o tamanho da janela em pixels (300 de largura por 320 de altura)
        setSize(300, 320);
        // Encerra o programa completamente ao clicar no botão 'X' da janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Centraliza a janela no meio da tela do monitor
        setLocationRelativeTo(null);
        // Define o layout principal da janela como BorderLayout (divide em Norte, Sul, Leste, Oeste e Centro) com espaçamento de 10px
        setLayout(new BorderLayout(10, 10));

        // Cria um painel superior ('pnlTopo') organizado em grade de 2 linhas e 1 coluna para o cabeçalho
        JPanel pnlTopo = new JPanel(new GridLayout(2, 1));
        // Cria o rótulo do título principal centralizado horizontalmente
        JLabel lblTitulo = new JLabel("Fórmula de Bhaskara", SwingConstants.CENTER);
        // Define a fonte do título como Arial, Negrito (BOLD), tamanho 16
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        // Cria o subtítulo mostrando a estrutura da equação do 2º grau, também centralizado
        JLabel lblSubtitulo = new JLabel("ax² + bx + c = 0", SwingConstants.CENTER);
        // Adiciona o título e o subtítulo dentro do painel superior
        pnlTopo.add(lblTitulo);
        pnlTopo.add(lblSubtitulo);
        // Posiciona o painel superior na região Norte (topo) da janela principal
        add(pnlTopo, BorderLayout.NORTH);

        // Cria o painel central ('pnlCentro') com grade de 6 linhas e 2 colunas, e espaçamento de 8px entre os itens
        JPanel pnlCentro = new JPanel(new GridLayout(6, 2, 8, 8));
        // Adiciona uma margem interna (padding) invisível ao redor do painel: 10px topo/base e 20px esquerda/direita
        pnlCentro.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Instancia os campos de texto de entrada para os coeficientes a, b e c
        txtA = new JTextField();
        txtB = new JTextField();
        txtC = new JTextField();
        // Instancia o botão com o texto "Calcular"
        btnCalcular = new JButton("Calcular");

        // Instancia o campo de resultado x' e bloqueia a digitação manual do usuário nele (apenas leitura)
        txtX1 = new JTextField();
        txtX1.setEditable(false);
        // Instancia o campo de resultado x'' e também o torna apenas leitura
        txtX2 = new JTextField();
        txtX2.setEditable(false);

        // Adiciona os rótulos e campos na grade do painel central (da esquerda para a direita, linha por linha)
        pnlCentro.add(new JLabel("Valor de a")); // Linha 1, Coluna 1
        pnlCentro.add(txtA);                     // Linha 1, Coluna 2
        pnlCentro.add(new JLabel("Valor de b")); // Linha 2, Coluna 1
        pnlCentro.add(txtB);                     // Linha 2, Coluna 2
        pnlCentro.add(new JLabel("Valor de c")); // Linha 3, Coluna 1
        pnlCentro.add(txtC);                     // Linha 3, Coluna 2
        pnlCentro.add(new JLabel(""));           // Linha 4, Coluna 1: espaço vazio para alinhar o botão à direita
        pnlCentro.add(btnCalcular);              // Linha 4, Coluna 2
        pnlCentro.add(new JLabel("x'"));         // Linha 5, Coluna 1
        pnlCentro.add(txtX1);                    // Linha 5, Coluna 2
        pnlCentro.add(new JLabel("x''"));        // Linha 6, Coluna 1
        pnlCentro.add(txtX2);                    // Linha 6, Coluna 2

        // Posiciona o painel central na região Centro (meio) da janela principal
        add(pnlCentro, BorderLayout.CENTER);

        // Registra a ação que será executada quando o usuário clicar no botão "Calcular"
        btnCalcular.addActionListener(e -> {
            // Inicia o bloco 'try' para tentar converter os textos e calcular sem travar o programa em caso de erro
            try {
                // Lê o texto dos campos, substitui vírgula por ponto e converte para número decimal (double)
                double a = Double.parseDouble(txtA.getText().replace(",", "."));
                double b = Double.parseDouble(txtB.getText().replace(",", "."));
                double c = Double.parseDouble(txtC.getText().replace(",", "."));

                // Verifica se 'a' é igual a zero (pois na equação do 2º grau 'a' não pode ser zero e evitamos divisão por zero)
                if (a == 0) {
                    // Exibe um aviso em pop-up para o usuário
                    JOptionPane.showMessageDialog(this, "O valor de 'a' não pode ser zero.");
                    // Interrompe a execução do cálculo imediatamente
                    return;
                }

                // Calcula o discriminante (Delta): Δ = b² - 4ac usando Math.pow(b, 2) para elevar b ao quadrado
                double delta = Math.pow(b, 2) - (4 * a * c);

                // Verifica se Delta é negativo (não existem raízes no conjunto dos números reais)
                if (delta < 0) {
                    // Exibe a mensagem informativa nos dois campos de resultado
                    txtX1.setText("Sem raiz real");
                    txtX2.setText("Sem raiz real");
                } else {
                    // Calcula a primeira raiz (x') somando a raiz quadrada de Delta (Math.sqrt)
                    double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                    // Calcula a segunda raiz (x'') subtraindo a raiz quadrada de Delta
                    double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                    // Formata ambas as raízes com 2 casas decimais e exibe nos respectivos campos de texto
                    txtX1.setText(String.format("%.2f", x1));
                    txtX2.setText(String.format("%.2f", x2));
                }
                // Captura erro caso o usuário digite letras, símbolos inválidos ou deixe algum campo vazio
            } catch (NumberFormatException ex) {
                // Mostra uma caixa de diálogo alertando sobre o erro de digitação
                JOptionPane.showMessageDialog(this, "Insira valores numéricos válidos.");
            }
        });
    }

    // Método principal (main): ponto de entrada onde a JVM inicia a execução da aplicação
    public static void main(String[] args) {
        // Inicia e exibe a janela na Thread de Despacho de Eventos (EDT), garantindo segurança visual no Swing
        SwingUtilities.invokeLater(() -> new Exercicio2Bhaskara().setVisible(true));
    }
}
