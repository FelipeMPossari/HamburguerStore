/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML.java to edit this template
 */
package projetohamburgueria;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Classe main do projeto, possui todas as telas, armazena o id do usuário logado e
 * a lista de produtos no carrinho do cliente. Possui o método "changeScreen" para 
 * trocar o stage para a tela necessitada.
 * 
 * @author Felipe
 */
public class ProjetoHamburgueria extends Application {
    
    private static Stage tela;
    public static int idUsuarioLogado;
    public static List<Produto> Carrinho = new ArrayList<>();
    private static Scene telaLogin;
    private static Scene telaCadastro;
    private static Scene telaPrincipalAdm;
    private static Scene telaProdutoAdm;
    private static Scene telaCadastroProduto;
    private static Scene telaListaProdutoAdm;
    private static Scene telaPrincipalCliente;
    private static Scene telaProdutoCliente;
    private static Scene telaCarrinho;
    private static Scene telaPedidosCliente;
    private static Scene telaPedidosAdm;
    private static Scene telaDados;
    
    @Override
     /**
     * Método de start do javafx que inicializa todas as telas
     * @param primaryStage recebe a tela para setar no stage primário
     */
    public void start(Stage primaryStage) throws Exception {
        tela = primaryStage;
        Parent login = FXMLLoader.load(getClass().getResource("TelaLogin.fxml"));
        telaLogin = new Scene(login);
        
        Parent cadastro = FXMLLoader.load(getClass().getResource("TelaCadastro.fxml"));
        telaCadastro = new Scene(cadastro);
        
        Parent principalAdm = FXMLLoader.load(getClass().getResource("TelaPrincipalAdm.fxml"));
        telaPrincipalAdm = new Scene(principalAdm);
        
        Parent cadastroProdutos = FXMLLoader.load(getClass().getResource("TelaProdutosCadastro.fxml"));
        telaCadastroProduto = new Scene(cadastroProdutos);
        
        Parent ProdutosAdm = FXMLLoader.load(getClass().getResource("TelaProdutosAdm.fxml"));
        telaProdutoAdm = new Scene(ProdutosAdm);
        
        Parent listaProdutoAdm = FXMLLoader.load(getClass().getResource("TelaListaProdutosAdm.fxml"));
        telaListaProdutoAdm = new Scene(listaProdutoAdm);
        
        Parent principalCliente = FXMLLoader.load(getClass().getResource("TelaPrincipalCliente.fxml"));
        telaPrincipalCliente = new Scene(principalCliente);
        
        Parent produtosCliente = FXMLLoader.load(getClass().getResource("TelaProdutosCliente.fxml"));
        telaProdutoCliente = new Scene(produtosCliente);
        
        Parent Carrinho = FXMLLoader.load(getClass().getResource("TelaCarrinho.fxml"));
        telaCarrinho = new Scene(Carrinho);
        
        Parent pedidosCliente = FXMLLoader.load(getClass().getResource("TelaPedidosCliente.fxml"));
        telaPedidosCliente = new Scene(pedidosCliente);
        
        Parent pedidosAdm = FXMLLoader.load(getClass().getResource("TelaPedidosAdm.fxml"));
        telaPedidosAdm = new Scene(pedidosAdm);
        
        Parent dados = FXMLLoader.load(getClass().getResource("TelaDados.fxml"));
        telaDados = new Scene(dados);
        
        primaryStage.setScene(telaLogin);
        primaryStage.show();
    }
     /**
     * Método que recebe a tela a ser trocada e seta ela como a principal
     * @param screen tela a ser exibida para o usuário
     */
    public static void changeScreen(String screen){
        switch(screen){
            case "telaLogin":
                tela.setScene(telaLogin);
            break;
            case "telaCadastro":
                tela.setScene(telaCadastro);
            break;
            case "telaPrincipalAdm":
                tela.setScene(telaPrincipalAdm);
            break;
            case "telaProdutosAdm":
                tela.setScene(telaProdutoAdm);
            break;
            case "telaCadastroProduto":
                tela.setScene(telaCadastroProduto);
            break;
            case "telaListaProdutoAdm":
                tela.setScene(telaListaProdutoAdm);
            break;
            case "telaPrincipalCliente":
                tela.setScene(telaPrincipalCliente);
            break;
            case "telaProdutoCliente":
                tela.setScene(telaProdutoCliente);
            break;
            case "telaCarrinho":
                tela.setScene(telaCarrinho);
            break;
            case "telaPedidosCliente":
                tela.setScene(telaPedidosCliente);
            break;
            case "telaPedidosAdm":
                tela.setScene(telaPedidosAdm);
            break;
            case "telaDados":
                tela.setScene(telaDados);
            break;
        }
    }
    
    public static int getIdUsuarioLogado(){
        return idUsuarioLogado;
    }
    
    public static void setIdUsuarioLogado(int idUsuario){
        ProjetoHamburgueria.idUsuarioLogado = idUsuario;
    }

    public static void main(String[] args) throws Exception {
        launch(args);
        
        
        
        
    }
    
}
