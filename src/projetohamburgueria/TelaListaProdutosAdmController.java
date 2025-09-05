/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package projetohamburgueria;

import java.net.URL;
import java.util.List;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

/**
 * Classe controladora da tela lista produtos adm Exibe todos os produtos
 * cadastrados no banco e permite exclusão ou alteração dos mesmos.
 *
 * @author Felipe
 */
public class TelaListaProdutosAdmController implements Initializable, Comandos {

    @FXML
    private Label labelErroAlteracao;

    @FXML
    private Label labelErroListagem;

    @FXML
    private Button btnConfirmar;

    @FXML
    private Button btnExcluir;

    @FXML
    private ComboBox<String> comboAlteraTipo;

    @FXML
    private Button btnAlterar;

    @FXML
    private Button btnAtualizar;

    @FXML
    private Button btnVoltar;

    @FXML
    private TextField txtAlteraDescricao;

    @FXML
    private TextField txtAlteraNome;

    @FXML
    private TextField txtAlteraId;

    @FXML
    private TextField txtAlteraPreco;

    @FXML
    private TextField txtAlteraQuantidade;

    @FXML
    private TableColumn<?, ?> descricaoProduto;

    @FXML
    private TableColumn<?, ?> idProduto;

    @FXML
    private TableView<Produto> listaProdutos;

    @FXML
    private TableColumn<?, ?> nomeProduto;

    @FXML
    private TableColumn<?, ?> precoProduto;

    @FXML
    private TableColumn<?, ?> quantidadeProduto;

    @FXML
    private TableColumn<?, ?> tipoProduto;

    /**
     * Método que realiza ação do botão "Confirmar", confirma alteração
     * e a realiza no banco de dados
     * 
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoConfirmar(ActionEvent event) {
        String nome, descricao, tipo;
        int id = 0, quantidade = 0;
        double preco = 0;
        id = Integer.parseInt(txtAlteraId.getText());
        nome = txtAlteraNome.getText();
        descricao = txtAlteraDescricao.getText();

        try {
            preco = Double.parseDouble(txtAlteraPreco.getText());
        } catch (Exception e) {
            preco = 0;
        }
        try {
            quantidade = Integer.parseInt(txtAlteraQuantidade.getText());
        } catch (Exception f) {
            quantidade = 0;
        }
        tipo = comboAlteraTipo.getValue();
        if (id == 0) {
            labelErroListagem.setText("Selecione um registro.");
        } else {
            labelErroListagem.setText("");
            if (preco == 0 || quantidade == 0 || quantidade < 0 || preco < 0) {
                labelErroAlteracao.setText("Preço ou quantidade inválida.");
            } else {
                if (nome.equals("") || descricao.equals("") || tipo.equals("")) {
                    labelErroAlteracao.setText("Preencha todos os campos.");
                } else {
                    Produto produto = new Produto(nome, descricao, preco, quantidade, tipo);
                    if (alterar(id, "Produto", produto)) {
                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                        alert.setTitle("Sucesso");
                        alert.setContentText("Produto alterado com sucesso");
                        alert.setHeaderText("Alteração realizada");
                        alert.showAndWait();
                    } else {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Erro");
                        alert.setContentText("Não foi possível alterar o produto");
                        alert.setHeaderText("Falha na alteração");
                        alert.showAndWait();
                    }
                    desabilitarCampos();
                    limparCampos();
                    labelErroAlteracao.setText("");
                    configurarLista();
                }
            }
        }
    }
    
    /**
     * Método que realiza ação do botão "Excluir", exclui produto
     * do banco de dados
     * 
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoExcluir(ActionEvent event) {
        int id;
        try {
            id = Integer.parseInt(txtAlteraId.getText());
        } catch (Exception e) {
            id = 0;
        }
        if (id == 0) {
            labelErroListagem.setText("Selecione um registro.");
        } else {
            id = Integer.parseInt(txtAlteraId.getText());
            if (excluir(id, "Produto")) {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Sucesso");
                alert.setContentText("Produto excluído com sucesso");
                alert.setHeaderText("Exclusão realizada");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erro");
                alert.setContentText("Não foi possível excluir o produto");
                alert.setHeaderText("Esse produto faz parte de um pedido e não pode ser excluído");
                alert.showAndWait();
            }
            desabilitarCampos();
            limparCampos();
            labelErroAlteracao.setText("");
        }
    }
    
    /**
     * Método que realiza ação do botão "Alterar", habilita os campos
     * para alteração
     * 
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoAlterar(ActionEvent event) {
        String id;
        try {
            id = txtAlteraId.getText();
        } catch (Exception e) {
            id = "";
        }
        if (id.equals("")) {
            labelErroListagem.setText("Selecione um registro.");
        } else {
            txtAlteraNome.setDisable(false);
            txtAlteraDescricao.setDisable(false);
            txtAlteraPreco.setDisable(false);
            txtAlteraQuantidade.setDisable(false);
            comboAlteraTipo.setDisable(false);
            btnConfirmar.setDisable(false);
        }
    }
    
    /**
     * Método que realiza ação do botão "Confirmar", atualiza listagem
     * de produtos
     * 
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoAtualizar(ActionEvent event) {
        configurarLista();
    }
    
    /**
     * Método que realiza ação do botão "Voltar", navega de volta
     * para a tela produtos adm
     * 
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoVoltar(ActionEvent event) {
        limparCampos();
        desabilitarCampos();
        ProjetoHamburgueria.changeScreen("telaProdutosAdm");
    }
    
    /**
     * Método que realiza ação ao clicar na listagem de produtos, preenche
     * os campos referentes ao produto clicado
     * 
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoClicarColuna(MouseEvent event) {
        int index = listaProdutos.getSelectionModel().getSelectedIndex();
        Produto produto = (Produto) listaProdutos.getItems().get(index);
        txtAlteraId.setText(String.valueOf(produto.getId()));
        txtAlteraNome.setText(produto.getNome());
        txtAlteraDescricao.setText(produto.getDescricao());
        txtAlteraPreco.setText(String.valueOf(produto.getPreco()));
        txtAlteraQuantidade.setText(String.valueOf(produto.getQuantidade()));
        comboAlteraTipo.setValue(produto.getTipo());

        desabilitarCampos();
    }
    /**
     * Método que limpa os campos da tela
     */
    private void limparCampos() {
        txtAlteraId.setText("");
        txtAlteraNome.setText("");
        txtAlteraDescricao.setText("");
        txtAlteraPreco.setText("");
        txtAlteraQuantidade.setText("");
        comboAlteraTipo.setValue("");
    }
    
    /**
     * Método que desabilita os campos da tela
     */
    private void desabilitarCampos() {
        txtAlteraNome.setDisable(true);
        txtAlteraDescricao.setDisable(true);
        txtAlteraPreco.setDisable(true);
        txtAlteraQuantidade.setDisable(true);
        comboAlteraTipo.setDisable(true);
        btnConfirmar.setDisable(true);
    }
    
    /**
     * Método que configura a lista a ser exibida na tela
     */
    private void configurarLista() {
        List<Produto> listagem = (List<Produto>) listar("Produto");
        ObservableList<Produto> data = FXCollections.observableArrayList(listagem);

        idProduto.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomeProduto.setCellValueFactory(new PropertyValueFactory<>("nome"));
        descricaoProduto.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        precoProduto.setCellValueFactory(new PropertyValueFactory<>("preco"));
        quantidadeProduto.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
        tipoProduto.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        listaProdutos.setItems(data);
    }
    
    /**
     * Método padrão do javafx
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
        comboAlteraTipo.setItems(options);
    }

}
