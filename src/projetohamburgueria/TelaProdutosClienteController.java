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
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

/**
 * Classe controladora da tela produtos cliente
 * exibe a listagem de produtos cadastrados no sistema,
 * permite adicionar ao carrinho o produto selecionado, com a
 * quantidade inserida
 *
 * @author Felipe
 */
public class TelaProdutosClienteController implements Initializable, Comandos {

    @FXML
    private Button btnAtualizar;

    @FXML
    private Button btnAdicionarCarrinho;

    @FXML
    private Button btnVoltar;

    @FXML
    private TableColumn<?, ?> descricaoProduto;

    @FXML
    private TableColumn<?, ?> nomeProduto;

    @FXML
    private TableColumn<?, ?> precoProduto;

    @FXML
    private TableView<Produto> tableProdutos;

    @FXML
    private TableColumn<?, ?> tipoProduto;

    @FXML
    private TextArea txtDescricao;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtPreco;

    @FXML
    private TextField txtQuantidade;

    @FXML
    private TextField txtTipo;

    @FXML
    private Label labelErro;
    
    /**
     * Método que realiza ação do botão "Adicionar ao carrinho", adiciona o
     * produto ao carrinho do cliente com a quantidade inserida
     * 
     * @param event eventro disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoAdicionarCarrinho(ActionEvent event) {
        int quantidade;
        int index = tableProdutos.getSelectionModel().getSelectedIndex();
        Produto produto = (Produto) tableProdutos.getItems().get(index);
        try {
            quantidade = Integer.parseInt(txtQuantidade.getText());
        } catch (Exception ex) {
            quantidade = 0;
        }
        if (quantidade == 0 || quantidade < 0) {
            labelErro.setText("Quantidade inválida");
        } else {
            produto.setQuantidade(quantidade);
            ProjetoHamburgueria.Carrinho.add(produto);
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Sucesso");
            alert.setContentText("Produto adicionado ao carrinho");
            alert.setHeaderText("Inserção concluída");
            alert.showAndWait();
            txtQuantidade.setText("");
            labelErro.setText("");
        }
    }
    
    /**
     * Método que realiza ação ao clicar na listagem, preenche
     * os campos com os dados do produto selecionado
     * 
     * @param event eventro disparado ao clicar na listagem
     */
    @FXML
    void acaoClicarColuna(MouseEvent event) {
        int index = tableProdutos.getSelectionModel().getSelectedIndex();
        Produto produto = (Produto) tableProdutos.getItems().get(index);
        txtId.setText(String.valueOf(produto.getId()));
        txtNome.setText(produto.getNome());
        txtDescricao.setText(produto.getDescricao());
        txtPreco.setText(String.valueOf(produto.getPreco()));
        txtTipo.setText(produto.getTipo());
    }
    
    /**
     * Método que realiza ação do botão "Voltar", navega
     * para a tela principal de cliente
     * 
     * @param event eventro disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoVoltar(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaPrincipalCliente");
        labelErro.setText("");
    }
    
    /**
     * Método que realiza ação do botão "Atualizar", atualiza a listagem
     * dos produtos
     * 
     * @param event eventro disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoAtualizar(ActionEvent event) {
        configurarLista();
        limparCampos();
    }
    
    /**
     * Método que limpa os campos da tela
     */
    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtDescricao.setText("");
        txtPreco.setText("");
        txtTipo.setText("");
        labelErro.setText("");
    }
    
    /**
     * Método que configura a listagem de produtos
     */
    private void configurarLista() {
        List<Produto> listagem = (List<Produto>) listar("Produto");
        ObservableList<Produto> data = FXCollections.observableArrayList(listagem);

        nomeProduto.setCellValueFactory(new PropertyValueFactory<>("nome"));
        descricaoProduto.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        precoProduto.setCellValueFactory(new PropertyValueFactory<>("preco"));
        tipoProduto.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        tableProdutos.setItems(data);
    }
    
    /**
     * Método padrão do javafx, insere os produtos na listagem
     * 
     * @param url parâmetro padrão do javafx
     * @param rb parâmetro padrão do javafx
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        List<Produto> listagem = (List<Produto>) listar("Produto");
        if (listagem.isEmpty() || listagem == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setContentText("Não foi possível carregar a lista.");
            alert.setHeaderText("Erro ao buscar a lista");
        } else {
            configurarLista();
        }
    }

}
