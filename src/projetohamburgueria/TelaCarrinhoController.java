/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package projetohamburgueria;

import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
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
 * Classe controladora da tela carrinho Exibe listagem de produtos no carrinho e
 * permite remoção de algum deles
 *
 * @author Felipe
 */
public class TelaCarrinhoController implements Initializable, Comandos {

    @FXML
    private Button btnAtualizar;

    @FXML
    private Button btnConfirmarPedido;

    @FXML
    private Button btnRemover;

    @FXML
    private Button btnVoltar;

    @FXML
    private TableColumn<?, ?> descricaoProduto;

    @FXML
    private Label labelErro;

    @FXML
    private TableColumn<?, ?> nomeProduto;

    @FXML
    private TableColumn<?, ?> precoProduto;

    @FXML
    private TableColumn<?, ?> quantidadeProduto;

    @FXML
    private TableView<Produto> tableCarrinho;

    @FXML
    private TableColumn<?, ?> tipoProduto;

    @FXML
    private TextArea txtDescricao;

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtPreco;

    @FXML
    private TextField txtQuantidade;

    @FXML
    private TextField txtTipo;

    @FXML
    private TextField txtTotal;

    @FXML
    private TextArea txtComentario;

    /**
     * Método que realiza ação do botão "Confirmar", realiza cadastro de pedido
     * no banco
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoConfirmarPedido(ActionEvent event) {
        double valorPedido = 0;
        int idPedido;
        String comentario = txtComentario.getText();
        List<Produto> listaProdutos = ProjetoHamburgueria.Carrinho;
        if (listaProdutos.isEmpty()) {
            labelErro.setText("Seu carrinho está vazio.");
        } else {
            for (Produto produto : listaProdutos) {
                valorPedido += produto.getPreco() * produto.getQuantidade();
            }
            long millis = System.currentTimeMillis();
            Pedido pedido = new Pedido(0, valorPedido, new java.sql.Date(millis), comentario, "Ativo", ProjetoHamburgueria.idUsuarioLogado);
            if (cadastrar("Pedido", pedido)) {
                idPedido = buscarIdUltimoPedido();
                if (idPedido == 0) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Erro");
                    alert.setContentText("Erro ao realizar compra");
                    alert.setHeaderText("Não foi possível recuperar seu pedido");
                    alert.showAndWait();
                } else {
                    for (Produto produto : listaProdutos) {
                        ProdutoPedido produtoPedido = new ProdutoPedido(produto.getQuantidade(), produto.getId(), idPedido);
                        cadastrar("ProdutoPedido", produtoPedido);
                    }
                    ProjetoHamburgueria.Carrinho = new ArrayList<>();
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Sucesso");
                    alert.setContentText("Pedido Cadastrado");
                    alert.setHeaderText("Seu pedido foi enviado");
                    alert.showAndWait();
                    configurarLista();
                    limparCampos();
                    ProjetoHamburgueria.changeScreen("telaPrincipalCliente");
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erro");
                alert.setContentText("Erro ao realizar compra");
                alert.setHeaderText("Não foi possível confirmar seu pedido");
                alert.showAndWait();
            }

        }
    }

    /**
     * Método que realiza ação do botão "Remover", remove o produto
     * do carrinho.
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoRemover(ActionEvent event) {
        int index = tableCarrinho.getSelectionModel().getSelectedIndex();
        Produto produto = (Produto) tableCarrinho.getItems().get(index);
        if (produto == null) {
            labelErro.setText("Selecione um produto.");
        } else {
            ProjetoHamburgueria.Carrinho.remove(produto);
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Sucesso");
            alert.setContentText("Produto removido");
            alert.setHeaderText("O produto não existe mais no seu carrinho");
            alert.showAndWait();
            configurarLista();
            limparCampos();
        }
    }
    
    /**
     * Método que realiza ação do botão "Atualizar", atualiza a listagem de
     * produtos no carrinho
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoAtualizar(ActionEvent event) {
        configurarLista();
        limparCampos();
    }
    
    /**
     * Método que realiza ação do botão "Voltar", navega
     * de volta para a tela principal de cliente
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoVoltar(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaPrincipalCliente");
        limparCampos();
    }
    
    /**
     * Método que realiza ação ao clicar na linha da tabela, mostra as
     * informações do produto selecionado
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoClicarColuna(MouseEvent event) {
        int index = tableCarrinho.getSelectionModel().getSelectedIndex();
        Produto produto = (Produto) tableCarrinho.getItems().get(index);
        txtNome.setText(produto.getNome());
        txtDescricao.setText(produto.getDescricao());
        txtPreco.setText(String.valueOf(produto.getPreco()));
        txtQuantidade.setText(String.valueOf(produto.getQuantidade()));
        txtTipo.setText(produto.getTipo());
    }
    /**
     * Método que limpa os campos da tela.
     */
    private void limparCampos() {
        txtNome.setText("");
        txtDescricao.setText("");
        txtPreco.setText("");
        txtQuantidade.setText("");
        txtTipo.setText("");
        txtComentario.setText("");
        labelErro.setText("");
    }
    
    /**
     * Método que configura a lista de produtos a ser exibida
     */
    private void configurarLista() {
        double total = 0;
        List<Produto> listagem = ProjetoHamburgueria.Carrinho;
        ObservableList<Produto> data = FXCollections.observableArrayList(listagem);

        nomeProduto.setCellValueFactory(new PropertyValueFactory<>("nome"));
        descricaoProduto.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        precoProduto.setCellValueFactory(new PropertyValueFactory<>("preco"));
        quantidadeProduto.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
        tipoProduto.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        tableCarrinho.setItems(data);

        for (Produto produto : listagem) {
            total += produto.getPreco() * produto.getQuantidade();
        }
        txtTotal.setText("R$: " + String.valueOf(total));
    }
    
    /**
     * Método de inicialização do javafx
     *
     * @param url parâmetro padrão do javafx
     * @param rb parâmetro padrão do javafx
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

}
