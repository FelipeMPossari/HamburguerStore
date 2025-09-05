/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package projetohamburgueria;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * Classe controladora para a tela de cadastro de produtos.
 * Esta classe valida as informações introduzidas pelo usuário
 * para o cadastro de um novo produto no banco de dados.
 * 
 * @author Felipe
 */
public class TelaProdutosCadastroController implements Comandos, Initializable {

    @FXML
    private ComboBox<String> ComboTipoCadastroProduto;

    @FXML
    private Button btnCadastroProduto;

    @FXML
    private Button btnVoltarCadastroProduto;

    @FXML
    private Label labelErroCadastroProduto;

    @FXML
    private TextField txtDescricaoCadastroProduto;

    @FXML
    private TextField txtNomeCadastroProduto;

    @FXML
    private TextField txtPrecoCadastroProduto;

    @FXML
    private TextField txtQuantidadeCadastroProduto;

    /**
     * Ação do botão "Cadastrar".
     * Valida os campos de entrada e tenta registrar um novo produto.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoCadastrarProduto(ActionEvent event) {
        labelErroCadastroProduto.setText("");
        String nome, descricao, tipo;
        double preco;
        int quantidade;
        nome = txtNomeCadastroProduto.getText();
        descricao = txtDescricaoCadastroProduto.getText();

        try {
            preco = Double.parseDouble(txtPrecoCadastroProduto.getText());
        } catch (NumberFormatException e) {
            preco = 0;
        }
        try {
            quantidade = Integer.parseInt(txtQuantidadeCadastroProduto.getText());
        } catch (NumberFormatException e) {
            quantidade = 0;
        }

        tipo = ComboTipoCadastroProduto.getValue();
        if (preco == 0 || preco < 0) {
            labelErroCadastroProduto.setText("Preço inválido, insira um número.");
        } else {
            if (quantidade == 0 || quantidade < 0) {
                labelErroCadastroProduto.setText("Quantidade inválida, insira um número inteiro.");
            } else {
                if (nome.equals("") || descricao.equals("") || tipo == null) {
                    labelErroCadastroProduto.setText("Preencha todos os campos.");
                } else {
                    Produto produto = new Produto(nome, descricao, preco, quantidade, tipo);
                    boolean result = cadastrar("Produto", produto);
                    if (result) {
                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                        alert.setTitle("Sucesso");
                        alert.setContentText("Produto cadastrado com sucesso");
                        alert.setHeaderText("Cadastro realizado");
                        if (alert.showAndWait() != null) {
                            txtDescricaoCadastroProduto.setText("");
                            txtNomeCadastroProduto.setText("");
                            txtPrecoCadastroProduto.setText("");
                            txtQuantidadeCadastroProduto.setText("");
                            labelErroCadastroProduto.setText("");
                            ComboTipoCadastroProduto.setValue("");
                            ProjetoHamburgueria.changeScreen("telaProdutosAdm");
                        } else{
                            labelErroCadastroProduto.setText("Não foi possível cadastrar o produto");
                        }
                    }
                }
            }
        }
    }

    /**
     * Ação do botão "Voltar".
     * Limpa os campos de entrada e navega de volta para a tela de intermediária de produtos.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoVoltarCadastroProduto(ActionEvent event) {
        limparCampos();
        ProjetoHamburgueria.changeScreen("telaProdutosAdm");
    }
    
    /**
     * Limpa todos os campos de entrada na tela de cadastro de produtos.
     */
    private void limparCampos(){
        txtDescricaoCadastroProduto.setText("");
        txtNomeCadastroProduto.setText("");
        txtPrecoCadastroProduto.setText("");
        txtQuantidadeCadastroProduto.setText("");
        ComboTipoCadastroProduto.setValue("");
    }

    /**
     * Função inicializadora da tela configura o ComboBox com as opções de tipos de produto.
     * 
     * @param url parâmetro padrão do javafx
     * @param rb parâmetro padrão do javafx
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ObservableList<String> options = FXCollections.observableArrayList(
                "Lanche",
                "Bebida",
                "Adicional"
        );
        ComboTipoCadastroProduto.setItems(options);
    }
}
