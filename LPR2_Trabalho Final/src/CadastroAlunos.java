import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class CadastroAlunos extends JFrame {
    private JTextField txtNome;
    private JTextField txtIdade;
    private JTextField txtPeso;
    private JTextField txtAltura;
    private JTextField txtObjetivo;

    private JButton btnIncluir;
    private JButton btnLimpar;
    private JButton btnApresentar;
    private JButton btnSair;

    private final Conexao conexao = new Conexao();

    public CadastroAlunos() {
        super("Cadastro de Alunos");
        inicializarComponentes();
        eventos();
    }

    public void inicializarComponentes() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 290);
        setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Cadastro de Alunos");

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 15));
        painelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 10, 10));

        txtNome = new JTextField();
        txtIdade = new JTextField();
        txtPeso = new JTextField();
        txtAltura = new JTextField();
        txtObjetivo = new JTextField();

        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(txtNome);
        painelCampos.add(new JLabel("Idade:"));
        painelCampos.add(txtIdade);
        painelCampos.add(new JLabel("Peso(kg):"));
        painelCampos.add(txtPeso);
        painelCampos.add(new JLabel("Altura(m):"));
        painelCampos.add(txtAltura);
        painelCampos.add(new JLabel("Objetivo:"));
        painelCampos.add(txtObjetivo);

        JPanel painelBotoes = new JPanel(new GridLayout(1, 4, 8, 0));

        btnIncluir = new JButton("Incluir");
        btnLimpar = new JButton("Limpar");
        btnApresentar = new JButton("Apresenta Dados");
        btnSair = new JButton("Sair");

        painelBotoes.add(btnIncluir);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnApresentar);
        painelBotoes.add(btnSair);

        painelPrincipal.add(painelCampos, BorderLayout.CENTER);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        setContentPane(painelPrincipal);
    }

    private void eventos() {
        btnIncluir.addActionListener(e -> IncluirAluno());
        btnLimpar.addActionListener(e -> LimparCampos());
        btnApresentar.addActionListener(e -> ApresentarDados());
        btnSair.addActionListener(e -> System.exit(0));
    }

    private Aluno leitura() {
        String nome = txtNome.getText();
        int idade = Integer.parseInt(txtIdade.getText().trim());
        float peso = Float.parseFloat(txtPeso.getText().trim().replace(",", "."));
        float altura = Float.parseFloat(txtAltura.getText().trim().replace(",", "."));
        String objetivo = txtObjetivo.getText().trim();

        return new Aluno(nome, idade, peso, altura, objetivo);
    }

    private void IncluirAluno() {
        try {
            Aluno aluno = leitura();
            conexao.incluir(aluno);
            JOptionPane.showMessageDialog(
                this,
                "Aluno incluído com sucesso!"
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro: Idade, Peso e Altura devem ser números válidos.",
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao incluir aluno no banco de dados: " + ex.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        };
    }

    private void LimparCampos() {
        txtNome.setText("");
        txtNome.requestFocus();
        txtIdade.setText("");
        txtPeso.setText("");
        txtAltura.setText("");
        txtObjetivo.setText("");
        
    }

    private void ApresentarDados() {
        try {
            Aluno aluno = leitura();
            String json = aluno.toJson();

            JOptionPane.showMessageDialog(
                this,
                json,
                "Dados do Aluno",
                JOptionPane.INFORMATION_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro: Idade, Peso e Altura devem ser números válidos.",
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}

//Gustavo Cardoso Muniz e Izadora Santos Silva
