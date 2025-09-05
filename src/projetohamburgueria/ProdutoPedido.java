/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetohamburgueria;

/**
 * Classe produtopedido que armazena produtos de determinado pedido
 * armazena atributos de produtopedido
 * 
 * @author Felipe
 */
public class ProdutoPedido {

    private int id, quantidade;
    private int idProduto;
    private int idPedido;
    
    public ProdutoPedido(){
        
    }

    public ProdutoPedido(int quantidade, int idProduto, int idPedido) {
        this.quantidade = quantidade;
        this.idProduto = idProduto;
        this.idPedido = idPedido;

    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }


    
}
