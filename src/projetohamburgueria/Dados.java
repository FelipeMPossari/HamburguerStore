/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetohamburgueria;

import java.sql.Date;
import java.text.SimpleDateFormat;

/**
 * Classe de dados que armazena todos os atributos de dados
 * para posterior exibição na tela dados
 * 
 * @author Felipe
 */
public class Dados {

    private double faturamento, mediaAvaliacoes, precoMedioPedidos;
    private int idClienteMaisCompras, quantidadeVendasNoDia, quantidadeVendasTotais, idProdutoMaisVendido, quantidadePedidosClienteMaisCompras;
    private String nomeClienteMaisCompras, nomeProdutoMaisVendido;
    private Date diaMaisVendas;

    public Dados() {

    }

    public int getQuantidadePedidosClienteMaisCompras() {
        return quantidadePedidosClienteMaisCompras;
    }

    public void setQuantidadePedidosClienteMaisCompras(int quantidadePedidosClienteMaisCompras) {
        this.quantidadePedidosClienteMaisCompras = quantidadePedidosClienteMaisCompras;
    }

    public double getFaturamento() {
        return faturamento;
    }

    public void setFaturamento(double faturamento) {
        this.faturamento = faturamento;
    }

    public double getMediaAvaliacoes() {
        return mediaAvaliacoes;
    }

    public void setMediaAvaliacoes(double mediaAvaliacoes) {
        this.mediaAvaliacoes = mediaAvaliacoes;
    }

    public double getPrecoMedioPedidos() {
        return precoMedioPedidos;
    }

    public void setPrecoMedioPedidos(double precoMedioPedidos) {
        this.precoMedioPedidos = precoMedioPedidos;
    }

    public int getIdClienteMaisCompras() {
        return idClienteMaisCompras;
    }

    public void setIdClienteMaisCompras(int idClienteMaisCompras) {
        this.idClienteMaisCompras = idClienteMaisCompras;
    }

    public int getQuantidadeVendasNoDia() {
        return quantidadeVendasNoDia;
    }

    public void setQuantidadeVendasNoDia(int quantidadeVendasNoDia) {
        this.quantidadeVendasNoDia = quantidadeVendasNoDia;
    }

    public int getQuantidadeVendasTotais() {
        return quantidadeVendasTotais;
    }

    public void setQuantidadeVendasTotais(int quantidadeVendasTotais) {
        this.quantidadeVendasTotais = quantidadeVendasTotais;
    }

    public int getIdProdutoMaisVendido() {
        return idProdutoMaisVendido;
    }

    public void setIdProdutoMaisVendido(int idProdutoMaisVendido) {
        this.idProdutoMaisVendido = idProdutoMaisVendido;
    }

    public String getNomeClienteMaisCompras() {
        return nomeClienteMaisCompras;
    }

    public void setNomeClienteMaisCompras(String nomeClienteMaisCompras) {
        this.nomeClienteMaisCompras = nomeClienteMaisCompras;
    }

    public String getNomeProdutoMaisVendido() {
        return nomeProdutoMaisVendido;
    }

    public void setNomeProdutoMaisVendido(String nomeProdutoMaisVendido) {
        this.nomeProdutoMaisVendido = nomeProdutoMaisVendido;
    }

    public Date getDiaMaisVendas() {
        return diaMaisVendas;
    }

    public void setDiaMaisVendas(Date diaMaisVendas) {
        this.diaMaisVendas = diaMaisVendas;
    }

}
