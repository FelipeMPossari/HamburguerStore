/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change esta licença
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit este template
 */
package projetohamburgueria;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

/**
 * Classe controladora da tela imtermediária de produtos
 * da visão administrador. Mostra os botões das telas seguintes.
 *
 * @author Felipe
 */
public class TelaProdutosAdmController implements Initializable, Comandos {

    @FXML
    private Button btnVoltar;
    
    @FXML
    private Button btnCadastroProduto;

    @FXML
    private Button btnListaProduto;

    /**
     * Trata a ação do botão "Cadastro".
     * Navega para a tela de cadastro de produto.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoCadastroProduto(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaCadastroProduto");
    }

    /**
     * Trata a ação do botão "Lista".
     * Navega para a tela de lista de produtos.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoListaProduto(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaListaProdutoAdm");
    }
    
    /**
     * Trata a ação do botão "Voltar".
     * Navega de volta para a tela principal de administração.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoVoltar(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaPrincipalAdm");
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
