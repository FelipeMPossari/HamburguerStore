/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package projetohamburgueria;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

/**
 * Classe controladora da tela principal de cliente, exibe os botões
 * para as telas seguintes.
 *
 * @author Felipe
 */
public class TelaPrincipalClienteController implements Initializable {

    @FXML
    private Button btnCarrinho;
    @FXML

    private Button btnSair;

    @FXML
    private Button btnPedidos;

    @FXML
    private Button btnProdutos;

    /**
     * Método que realiza ação do botão "Carrinho", navega
     * para a tela carrinho
     * 
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoCarrinho(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaCarrinho");
    }
    
    /**
     * Método que realiza ação do botão "Pedidos", navega
     * para a tela pedidos
     * 
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoPedidos(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaPedidosCliente");
    }
    
    /**
     * Método que realiza ação do botão "Produtos", navega
     * para a tela produtos
     * 
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoProdutos(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaProdutoCliente");
    }
    
    /**
     * Método que realiza ação do botão "Sair", navega
     * para a tela login
     * 
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoSair(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaLogin");
    }
    
    /**
     * Método padrão do javafx
     * 
     * @param url parâmetro padrão do javafx
     * @param rb parâmetro padrão do javafx
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

}
