/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package projetohamburgueria;

import java.net.URL;
import java.util.ArrayList;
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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

/**
 * Classe controladora da tela pedidos cliente, exibe os pedidos
 * realizados pelo cliente e possui 3 botões para buscar os 3
 * estágios que os pedidos podem estar. Permite avaliação do pedido caso ele
 * esteja finalizado.
 *
 * @author Felipe
 */
public class TelaPedidosClienteController implements Initializable, Comandos {

    @FXML
    private Button btnConfirmar;

    @FXML
    private Button btnAvaliar;

    @FXML
    private Button btnAtivos;

    @FXML
    private Button btnEmAndamento;

    @FXML
    private Button btnFinalizados;

    @FXML
    private Button btnVoltar;

    @FXML
    private Label labelErro;

    @FXML
    private ComboBox<Integer> boxAvaliacao;

    @FXML
    private TableColumn<?, ?> comentarioPedido;

    @FXML
    private TableColumn<?, ?> avaliacaoPedido;

    @FXML
    private TableColumn<?, ?> dataPedido;

    @FXML
    private TableColumn<?, ?> descricaoProduto;

    @FXML
    private TableColumn<?, ?> estadoPedido;

    @FXML
    private TableColumn<?, ?> idPedido;

    @FXML
    private TableColumn<?, ?> nomeProduto;

    @FXML
    private TableColumn<?, ?> precoPedido;

    @FXML
    private TableColumn<?, ?> precoProduto;

    @FXML
    private TableColumn<?, ?> quantidadeProduto;

    @FXML
    private TableView<Pedido> tablePedidos;

    @FXML
    private TableView<Produto> tableProdutos;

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
    private TextArea txtComentario;
    
    /**
     * Método que realiza ação do botão "Avaliar", exibe o campo para selecionar
     * avaliação e o botão para confirmar avaliação
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoAvaliar(ActionEvent event) {
        int index = tablePedidos.getSelectionModel().getSelectedIndex();
        Pedido pedido = (Pedido) tablePedidos.getItems().get(index);
        if (!pedido.getEstado().equals("Finalizado")) {
            labelErro.setText("Não é possivel avaliar um pedido não finalizado");
        } else {
            if (pedido.getAvaliacao() != 0) {
                labelErro.setText("O pedido selecionado já foi avaliado");
            } else {
                boxAvaliacao.setVisible(true);
                boxAvaliacao.setValue(1);
                btnConfirmar.setVisible(true);
            }
        }
    }
    
    /**
     * Método que realiza ação do botão "Confirmar", realiza o cadastro
     * da avaliação no pedido selecionado
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoConfirmar(ActionEvent event) {
        int index = tablePedidos.getSelectionModel().getSelectedIndex();
        Pedido pedido = (Pedido) tablePedidos.getItems().get(index);
        int id = pedido.getId();
        int avaliacao = boxAvaliacao.getValue();
        if (alterarAvaliacaoPedido(id, avaliacao)) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Sucesso");
            alert.setContentText("Pedido alterado");
            alert.setHeaderText("Avaliação registrada");
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setContentText("Não foi possível alterar o pedido");
            alert.setHeaderText("Avaliação não registrada");
            alert.showAndWait();
        }
        boxAvaliacao.setVisible(false);
        btnConfirmar.setVisible(false);
        List<Pedido> pedidosFinalizados = (List<Pedido>) listar("PedidosFinalizados");
        configurarListaPedidos(pedidosFinalizados);
        labelErro.setText("");
    }
    
    /**
     * Método que realiza ação do botão "Ativos", atualiza a listagem
     * para os pedidos ativos do cliente logado
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoAtivos(ActionEvent event) {
        List<Pedido> pedidosAtivos = (List<Pedido>) listar("PedidosAtivos");
        configurarListaPedidos(pedidosAtivos);
    }
    
    /**
     * Método que realiza ação do botão "Em andamento", atualiza a listagem
     * para os pedidos em andamento do cliente logado
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoEmAndamento(ActionEvent event) {
        List<Pedido> pedidosEmAndamento = (List<Pedido>) listar("PedidosEmAndamento");
        configurarListaPedidos(pedidosEmAndamento);
    }
    
    /**
     * Método que realiza ação do botão "Finalizado", atualiza a listagem
     * para os pedidos finalizados do cliente logado
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoFinalizados(ActionEvent event) {
        List<Pedido> pedidosFinalizados = (List<Pedido>) listar("PedidosFinalizados");
        configurarListaPedidos(pedidosFinalizados);
    }
    
    /**
     * Método que realiza ação do botão "Voltar", navega de volta para 
     * a tela principal de cliente
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoVoltar(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaPrincipalCliente");
        limparCampos();
        txtComentario.setText("");
        labelErro.setText("");
    }
    
    /**
     * Método que realiza ação ao clicar na listagem de pedido,
     * preenche a listagem de produto com os produtos do pedido selecionado
     * e preenche o campo de comentario do pedido
     *
     * @param event evento disparado ao clicar na listagem
     */
    @FXML
    void acaoClicarColunaPedido(MouseEvent event) {
        int index = tablePedidos.getSelectionModel().getSelectedIndex();
        int id;
        List<ProdutoListagemPedido> listaProdutosListagem = new ArrayList<>();
        List<ProdutoPedido> produtosPedido;
        List<Produto> listaProdutos;
        String comentario;

        Pedido pedido = (Pedido) tablePedidos.getItems().get(index);

        id = pedido.getId();
        comentario = pedido.getComentario();
        txtComentario.setText(comentario);
        produtosPedido = buscarProdutosPedido(id);

        for (ProdutoPedido produto : produtosPedido) {
            ProdutoListagemPedido produtoListagem = new ProdutoListagemPedido(produto.getIdProduto(), produto.getQuantidade());
            listaProdutosListagem.add(produtoListagem);
        }
        listaProdutos = buscarProdutos(listaProdutosListagem);
        configurarListaProdutos(listaProdutos);
        limparCampos();
    }
    
    /**
     * Método que realiza ação ao clicar na listagem de produto,
     * preenche os campos referentes ao produto selecionado
     *
     * @param event evento disparado ao clicar na listagem
     */
    @FXML
    void acaoClicarColunaProduto(MouseEvent event) {
        int index = tableProdutos.getSelectionModel().getSelectedIndex();
        Produto produto = (Produto) tableProdutos.getItems().get(index);
        txtNome.setText(produto.getNome());
        txtDescricao.setText(produto.getDescricao());
        txtQuantidade.setText(String.valueOf(produto.getQuantidade()));
        txtPreco.setText(String.valueOf(produto.getPreco()));
        txtTipo.setText(produto.getTipo());
    }
    
    /**
     * Método que configura a lista de produtos
     *
     * @param listagem lista de produtos a serem exibidos
     */
    private void configurarListaProdutos(List<Produto> listagem) {
        ObservableList<Produto> data = FXCollections.observableArrayList(listagem);

        nomeProduto.setCellValueFactory(new PropertyValueFactory<>("nome"));
        precoProduto.setCellValueFactory(new PropertyValueFactory<>("preco"));
        descricaoProduto.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        quantidadeProduto.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
        tipoProduto.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        tableProdutos.setItems(data);
    }
    
    /**
     * Método que configura a lista de pedidos
     *
     * @param listagem lista de produtos a serem exibidos
     */
    private void configurarListaPedidos(List<Pedido> listagem) {
        ObservableList<Pedido> data = FXCollections.observableArrayList(listagem);

        idPedido.setCellValueFactory(new PropertyValueFactory<>("id"));
        precoPedido.setCellValueFactory(new PropertyValueFactory<>("preco"));
        comentarioPedido.setCellValueFactory(new PropertyValueFactory<>("comentario"));
        dataPedido.setCellValueFactory(new PropertyValueFactory<>("data"));
        estadoPedido.setCellValueFactory(new PropertyValueFactory<>("estado"));
        avaliacaoPedido.setCellValueFactory(new PropertyValueFactory<>("avaliacao"));

        tablePedidos.setItems(data);
    }
    
    /**
     * Método que limpa os campos da tela
     */
    private void limparCampos() {
        txtNome.setText("");
        txtQuantidade.setText("");
        txtTipo.setText("");
        txtDescricao.setText("");
        txtPreco.setText("");
    }
    
    /**
     * Método padrão do javafx, inicializa os campos possíveis para o
     * combo box de avaliação
     * 
     * @param url parâmetro padrão do javafx
     * @param rb parâmetro padrão do javafx
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        ObservableList<Integer> options = FXCollections.observableArrayList(
                1,
                2,
                3,
                4,
                5
        );
        boxAvaliacao.setItems(options);

    }

}
