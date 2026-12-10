package br.senac.rhapi.dao;
import br.senac.rhapi.config.Conexao;
import br.senac.rhapi.model.Funcionario;
import org.springframework.stereotype.Repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
@Repository
public class FuncionarioDAO {
    private static final String SELECT_BASE =
            "SELECT f.id, f.nome, f.cpf, f.email, f.departamento_id, f.cargo_id, " +
                    "d.nome AS departamento, c.titulo AS cargo, c.salario_base " +
                    "FROM funcionario f " +
                    "JOIN departamento d ON f.departamento_id = d.id " +
                    "JOIN cargo c ON f.cargo_id = c.id ";
    public List<Funcionario> listar() throws SQLException {
        List<Funcionario> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConexao();
             PreparedStatement st = conn.prepareStatement(SELECT_BASE + "ORDER BY f.nome");
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                lista.add(montar(rs));
            }
        }
        return lista;
    }
    public Funcionario buscarPorId(int id) throws SQLException {
        try (Connection conn = Conexao.getConexao();
             PreparedStatement st = conn.prepareStatement(SELECT_BASE + "WHERE f.id = ?")) {
            st.setInt(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return montar(rs);
                }
            }
        }
        return null; // não achou: quem decide o que fazer é o Service
    }
    public void inserir(Funcionario f) throws SQLException {
        String sql = "INSERT INTO funcionario (nome, cpf, email, departamento_id, cargo_id) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, f.getNome());
            st.setString(2, f.getCpf());
            st.setString(3, f.getEmail());
            st.setInt(4, f.getDepartamentoId());
            st.setInt(5, f.getCargoId());
            st.executeUpdate();
        }
    }
    public boolean atualizar(Funcionario f) throws SQLException {
        String sql = "UPDATE funcionario SET nome = ?, email = ?, departamento_id = ?, cargo_id = ? "
                + "WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, f.getNome());
            st.setString(2, f.getEmail());
            st.setInt(3, f.getDepartamentoId());
            st.setInt(4, f.getCargoId());
            st.setInt(5, f.getId());
            return st.executeUpdate() > 0; // false = nenhum registro com esse id
        }
    }
    public boolean deletar(int id) throws SQLException {
        try (Connection conn = Conexao.getConexao();
             PreparedStatement st = conn.prepareStatement("DELETE FROM funcionario WHERE id = ?")) {
            st.setInt(1, id);
            return st.executeUpdate() > 0;
        }
    }
    // traduz uma linha do banco (snake_case) para um objeto Java (camelCase)
    private Funcionario montar(ResultSet rs) throws SQLException {
        Funcionario f = new Funcionario();
        f.setId(rs.getInt("id"));
        f.setNome(rs.getString("nome"));
        f.setCpf(rs.getString("cpf"));
        f.setEmail(rs.getString("email"));
        f.setDepartamentoId(rs.getInt("departamento_id"));
        f.setCargoId(rs.getInt("cargo_id"));
        f.setDepartamento(rs.getString("departamento"));
        f.setCargo(rs.getString("cargo"));
        f.setSalario(rs.getBigDecimal("salario_base"));
        return f;
    }
}
