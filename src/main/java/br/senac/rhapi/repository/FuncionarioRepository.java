package br.senac.rhapi.repository;

import br.senac.rhapi.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {

    List<Funcionario> findByDepartamentoNome(String nome);

    List<Funcionario> findByCargoTitulo(String nome);

    boolean existsByCpf(String cpf);
}