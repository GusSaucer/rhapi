package br.senac.rhapi.service;

import br.senac.rhapi.exception.RecursoNaoEncontradoException;
import br.senac.rhapi.exception.RegraNegocioException;
import br.senac.rhapi.model.Funcionario;
import br.senac.rhapi.repository.CargoRepository;
import br.senac.rhapi.repository.DepartamentoRepository;
import br.senac.rhapi.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;
    private final DepartamentoRepository departamentoRepository;
    private final CargoRepository cargoRepository;

    public FuncionarioService(FuncionarioRepository repository,
                              DepartamentoRepository departamentoRepository,
                              CargoRepository cargoRepository) {
        this.repository = repository;
        this.departamentoRepository = departamentoRepository;
        this.cargoRepository = cargoRepository;
    }

    public List<Funcionario> listar() {
        return repository.findAll();
    }

    public List<Funcionario> listarPorDepartamento(String nome) {
        return repository.findByDepartamentoNome(nome);
    }

    public Funcionario buscarPorId(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Funcionário " + id + " não encontrado"));
    }

    public Funcionario cadastrar(Funcionario f) {
        validar(f);
        if (repository.existsByCpf(f.getCpf())) {
            throw new RegraNegocioException("CPF já cadastrado");
        }
        return repository.save(f);          // id null → INSERT
    }

    public Funcionario atualizar(int id, Funcionario dados) {
        Funcionario f = buscarPorId(id);    // 404 se não existir
        f.setNome(dados.getNome());
        f.setEmail(dados.getEmail());
        f.setDepartamento(dados.getDepartamento());
        f.setCargo(dados.getCargo());
        validar(f);
        return repository.save(f);          // id preenchido → UPDATE
    }

    public void deletar(int id) {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Funcionário " + id + " não encontrado");
        }
        repository.deleteById(id);
    }

    private void validar(Funcionario f) {
        if (f.getNome() == null || f.getNome().isBlank()) {
            throw new RegraNegocioException("Nome é obrigatório");
        }
        if (f.getCpf() == null || !f.getCpf().matches("\\d{11}")) {
            throw new RegraNegocioException("CPF deve ter 11 dígitos numéricos");
        }
        if (f.getDepartamento() == null || f.getDepartamento().getId() == null
                || f.getCargo() == null || f.getCargo().getId() == null) {
            throw new RegraNegocioException("Informe o id do departamento e do cargo");
        }
        // troca o objeto que veio só com id pelo registro completo do banco
        f.setDepartamento(departamentoRepository.findById(f.getDepartamento().getId())
                .orElseThrow(() -> new RegraNegocioException("Departamento inexistente")));
        f.setCargo(cargoRepository.findById(f.getCargo().getId())
                .orElseThrow(() -> new RegraNegocioException("Cargo inexistente")));
    }
}