package br.senac.rhapi.model;
import java.math.BigDecimal;
public class Funcionario {
    private int id;
    private String nome;
    private String cpf;
    private String email;
    private int departamentoId;
    private int cargoId;
    // preenchidos pelo JOIN, só para exibição
    private String departamento;
    private String cargo;
    private BigDecimal salario;
    public Funcionario() { }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }
    public int getDepartamentoId() { return departamentoId; }
    public void setDepartamentoId(int departamentoId) { this.departamentoId = departamentoId; }
    public int getCargoId() { return cargoId; }
    public void setCargoId(int cargoId) { this.cargoId = cargoId; }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public BigDecimal getSalario() { return salario; }
    public void setSalario(BigDecimal salario) { this.salario = salario; }
}