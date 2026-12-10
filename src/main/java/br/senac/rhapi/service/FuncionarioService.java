package br.senac.rhapi.service;
import br.senac.rhapi.dao.FuncionarioDAO;
import br.senac.rhapi.exception.RecursoNaoEncontradoException;
import br.senac.rhapi.exception.RegraNegocioException;
import br.senac.rhapi.model.Funcionario;
import org.springframework.stereotype.Service;
import java.sql.SQLException;
import java.util.List;
@Service
public class FuncionarioService {
    private final FuncionarioDAO dao;
    // o Spring entrega o DAO pronto aqui (injeção de dependência)
    public FuncionarioService(FuncionarioDAO dao) {
        this.dao = dao;
    }
    public List<Funcionario> listar() throws SQLException {return dao.listar();
    }
    public Funcionario buscarPorId(int id) throws SQLException {
        Funcionario f = dao.buscarPorId(id);
        if (f == null) {
            throw new RecursoNaoEncontradoException("Funcionário " + id + " não encontrado");
        }
        return f;
    }
    public void cadastrar(Funcionario f) throws SQLException {
        validar(f);
        if (f.getCpf() == null || !f.getCpf().matches("\\d{11}")) {
            throw new RegraNegocioException("CPF deve ter 11 dígitos numéricos");
        }
        dao.inserir(f);
    }
    public void atualizar(int id, Funcionario f) throws SQLException {
        validar(f);
        f.setId(id); // o id vem da URL, não do JSON
        if (!dao.atualizar(f)) {
            throw new RecursoNaoEncontradoException("Funcionário " + id + " não encontrado");
        }
    }
    public void deletar(int id) throws SQLException {
        if (!dao.deletar(id)) {
            throw new RecursoNaoEncontradoException("Funcionário " + id + " não encontrado");
        }
    }
    private void validar(Funcionario f) {
        if (f.getNome() == null || f.getNome().isBlank()) {
            throw new RegraNegocioException("Nome é obrigatório");
        }
        if (f.getDepartamentoId() <= 0 || f.getCargoId() <= 0) {
            throw new RegraNegocioException("Informe departamentoId e cargoId");
        }
    }
}
