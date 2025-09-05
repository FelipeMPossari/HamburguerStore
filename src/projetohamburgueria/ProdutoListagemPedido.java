/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetohamburgueria;

/**
 * Classe auxiliar para exibição de produto na listagem de determinadas telas
 * 
 * @author Felipe
 */
public class ProdutoListagemPedido {
    private int id, quantidade;

    public ProdutoListagemPedido(int id, int quantidade) {
        this.id = id;
        this.quantidade = quantidade;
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
    
    
}
