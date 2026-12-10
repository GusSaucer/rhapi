package br.senac.rhapi.controller;
import br.senac.rhapi.model.Funcionario;
import br.senac.rhapi.service.FuncionarioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.sql.SQLException;
import java.util.List;
@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {
    private final FuncionarioService service;
    public FuncionarioController(FuncionarioService service) {
        this.service = service;
    }
    @GetMapping // GET /funcionarios
    public List<Funcionario> listar() throws SQLException {
        return service.listar();
    }
    @GetMapping("/{id}") // GET /funcionarios/3
    public Funcionario buscar(@PathVariable int id) throws SQLException {
        return service.buscarPorId(id);
    }
    @PostMapping // POST /funcionarios
    @ResponseStatus(HttpStatus.CREATED) // 201
    public void cadastrar(@RequestBody Funcionario f) throws SQLException {
        service.cadastrar(f);
    }
    @PutMapping("/{id}") // PUT /funcionarios/3
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204
    public void atualizar(@PathVariable int id, @RequestBody Funcionario f) throws SQLException {
        service.atualizar(id, f);
    }
    @DeleteMapping("/{id}") // DELETE /funcionarios/3
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204
    public void deletar(@PathVariable int id) throws SQLException {
        service.deletar(id);
    }
}
