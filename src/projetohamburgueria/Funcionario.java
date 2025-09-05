/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetohamburgueria;

/**
 * Classe funcionário que herda de usuario
 * armazena atributos de funcionario
 * 
 * @author Felipe
 */
public class Funcionario extends Usuario {

    private String cargo;
    private double salario;

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public Funcionario(String cargo, double salario, String nome, String usuario, String senha, String tipo) {
        super(nome, usuario, senha, tipo);
        this.cargo = cargo;
        this.salario = salario;
    }
}
