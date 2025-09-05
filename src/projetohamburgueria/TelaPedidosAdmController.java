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
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

/**
 * Classe controladora para a tela de pedidos do admnistrador.
 * Esta classe mostra os pedidos e seus respectivos produtos e 
 * permite a alteração do estado do pedido pelo administrador
 * 
 * @author Felipe
 */
public class TelaPedidosAdmController implements Initializable, Comandos {

    @FXML
    private Button btnAlterarEstado;

    @FXML
    private Button btnAtivos;

    @FXML
    private Button btnEmAndamento;

    @FXML
    private Button btnFinalizados;

    @FXML
    private Button btnVoltar;

    @FXML
    private TableColumn<?, ?> comentarioPedido;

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
    private TextArea txtEndereco;
    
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

    @FXML
    private Label labelErro;

    /**
     * Trata a ação do botão "Alterar Estado".
     * Altera o estado do pedido selecionado, se possível, e atualiza a lista de pedidos exibida.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoAlterarEstado(ActionEvent event) {
        int index = tablePedidos.getSelectionModel().getSelectedIndex();
        Pedido pedido = (Pedido) tablePedidos.getItems().get(index);
        if (pedido.getEstado().equals("Finalizado")) {
            labelErro.setText("Não é possível alterar estado de pedido finalizado");
        } else {
            if (alterarEstadoPedido(pedido)) {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Sucesso");
                alert.setContentText("Pedido alterado");
                alert.setHeaderText("O estado do pedido foi alterado com sucesso");
                alert.showAndWait();
                labelErro.setText("");
                if (pedido.getEstado().equals("Ativo")) {
                    List<Pedido> pedidosAtivos = (List<Pedido>) listar("PedidosAtivosAdm");
                    configurarListaPedidos(pedidosAtivos);
                } else {
                    List<Pedido> pedidosEmAndamento = (List<Pedido>) listar("PedidosEmAndamentoAdm");
                    configurarListaPedidos(pedidosEmAndamento);
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erro");
                alert.setContentText("Erro ao alterar pedido");
                alert.setHeaderText("Não foi possível alterar o estado do pedido");
                alert.showAndWait();
                labelErro.setText("");
            }
        }
    }

    /**
     * Trata a ação do botão "Ativos".
     * Exibe a lista de pedidos ativos.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoAtivos(ActionEvent event) {
        List<Pedido> pedidosAtivos = (List<Pedido>) listar("PedidosAtivosAdm");
        configurarListaPedidos(pedidosAtivos);
    }

    /**
     * Trata a ação do botão "Em Andamento".
     * Exibe a lista de pedidos em andamento.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoEmAndamento(ActionEvent event) {
        List<Pedido> pedidosEmAndamento = (List<Pedido>) listar("PedidosEmAndamentoAdm");
        configurarListaPedidos(pedidosEmAndamento);
    }

    /**
     * Trata a ação do botão "Finalizados".
     * Exibe a lista de pedidos finalizados.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoFinalizados(ActionEvent event) {
        List<Pedido> pedidosFinalizados = (List<Pedido>) listar("PedidosFinalizadosAdm");
        configurarListaPedidos(pedidosFinalizados);
    }

    /**
     * Trata a ação do botão "Voltar".
     * Navega de volta para a tela principal de administrador e limpa os campos de entrada.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoVoltar(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaPrincipalAdm");
        limparCampos();
        txtEndereco.setText("");
        txtComentario.setText("");
        labelErro.setText("");
    }

    /**
     * Trata o clique em uma linha da tabela de pedidos.
     * Exibe os detalhes do pedido selecionado e os produtos associados a ele.
     * 
     * @param event evento de clique do mouse na tabela de pedidos
     */
    @FXML
    void acaoClicarColunaPedido(MouseEvent event) {
        int index = tablePedidos.getSelectionModel().getSelectedIndex();
        int id, idcliente;
        List<ProdutoListagemPedido> listaProdutosListagem = new ArrayList<>();
        List<ProdutoPedido> produtosPedido;
        List<Produto> listaProdutos;
        String comentario;

        Pedido pedido = (Pedido) tablePedidos.getItems().get(index);

        id = pedido.getId();
        idcliente = pedido.getIdCliente();
        txtEndereco.setText(buscarEndereco(idcliente));
        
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
     * Trata o clique em uma linha da tabela de produtos.
     * Exibe os detalhes do produto selecionado nos campos de entrada.
     * 
     * @param event evento de clique do mouse na tabela de produtos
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
     * Configura a tabela de produtos com a lista de produtos fornecida.
     * 
     * @param listagem a lista de produtos a ser exibida na tabela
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
     * Configura a tabela de pedidos com a lista de pedidos fornecida.
     * 
     * @param listagem a lista de pedidos a ser exibida na tabela
     */
    private void configurarListaPedidos(List<Pedido> listagem) {
        ObservableList<Pedido> data = FXCollections.observableArrayList(listagem);

        idPedido.setCellValueFactory(new PropertyValueFactory<>("id"));
        precoPedido.setCellValueFactory(new PropertyValueFactory<>("preco"));
        comentarioPedido.setCellValueFactory(new PropertyValueFactory<>("comentario"));
        dataPedido.setCellValueFactory(new PropertyValueFactory<>("data"));
        estadoPedido.setCellValueFactory(new PropertyValueFactory<>("estado"));

        tablePedidos.setItems(data);
    }

    /**
     * Limpa todos os campos de entrada na tela de pedidos administrador.
     */
    private void limparCampos() {
        txtNome.setText("");
        txtQuantidade.setText("");
        txtTipo.setText("");
        txtDescricao.setText("");
        txtPreco.setText("");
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
