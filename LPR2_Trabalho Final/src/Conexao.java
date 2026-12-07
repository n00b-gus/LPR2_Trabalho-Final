import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Conexao {
    private static final String url =
        "jdbc:sqlserver://localhost:1433;databaseName=CadastroAlunos;encrypt=true;trustServerCertificate=true;";
    private static final String usuario = "sa";
    private static final String senha = "1234";

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(url, usuario, senha);
    }

    public void incluir(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO dados (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getIdade());
            stmt.setFloat(3, aluno.getPeso());
            stmt.setFloat(4, aluno.getAltura());
            stmt.setString(5, aluno.getObjetivo());

            stmt.executeUpdate();
        }
    }
}

//Gustavo Cardoso Muniz e Izadora Santos Silva