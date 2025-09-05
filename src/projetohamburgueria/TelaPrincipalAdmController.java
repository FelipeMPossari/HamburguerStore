/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt para mudar esta licença
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java para editar este template
 */
package projetohamburgueria;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

/**
 * Classe controladora da tela intermediária principal da visão admnistrador
 * Mostra os botões das telas seguintes.
 * @author Felipe
 */
public class TelaPrincipalAdmController implements Initializable {

    @FXML
    private Button btnSair;

    @FXML
    private Button btnDados;

    @FXML
    private Button btnPedidos;

    @FXML
    private Button btnProdutos;

    /**
     * Trata a ação do botão "Dados".
     * Navega para a tela de dados.
     *
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoDados(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaDados");
    }

    /**
     * Trata a ação do botão "Pedidos".
     * Navega para a tela de pedidos.
     *
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoPedidos(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaPedidosAdm");
    }

    /**
     * Trata a ação do botão "Sair".
     * Navega para a tela de login.
     *
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoSair(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaLogin");
    }

    /**
     * Trata a ação do botão "Produtos".
     * Navega para a tela de produtos.
     *
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoProdutos(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaProdutosAdm");
    }

    /**
     * @param url parâmetro padrão do javafx
     * @param rb parâmetro padrão do javafx
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Método de inicialização
    }

}
