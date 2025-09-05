/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetohamburgueria;

import java.sql.Date;

/**
 * Classe pedido que armazena atributos do pedido
 * 
 * @author Felipe
 */
public class Pedido {

    private int id, avaliacao, idCliente;
    private double preco;
    private java.sql.Date data;
    private String comentario, estado;

    public Pedido() {

    }

    public Pedido(int avaliacao, double preco, Date data, String comentario, String estado, int idCliente) {
        this.avaliacao = avaliacao;
        this.preco = preco;
        this.data = data;
        this.comentario = comentario;
        this.estado = estado;
        this.idCliente = idCliente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(int avaliacao) {
        this.avaliacao = avaliacao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}
