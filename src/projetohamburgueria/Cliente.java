/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetohamburgueria;

/**
 * Classe cliente que herda de usuário
 * armazena todos os atributos de cliente
 * 
 * @author Felipe
 */
public class Cliente extends Usuario {

    private String cpf, telefone, endereco;

    public Cliente(String nome, String usuario, String senha, String tipo, String cpf, String telefone, String endereco) {
        super(nome, usuario, senha, tipo);
        this.cpf = cpf;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
