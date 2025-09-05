/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package projetohamburgueria;

import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

/**
 * Classe controladora para a tela de exibição de dados.
 * Esta classe consulta o banco de dados e traz os dados solicitados 
 * para a tela.
 * 
 * @author Felipe
 */
public class TelaDadosController implements Initializable, Comandos {

    @FXML
    private Button btnAtualizar;

    @FXML
    private Button btnVoltar;

    @FXML
    private TextField txtClienteMaisCompras;

    @FXML
    private TextField txtDiaMaisVendas;

    @FXML
    private TextField txtFaturamento;

    @FXML
    private TextField txtMediaAvaliacoes;

    @FXML
    private TextField txtPrecoMedioPedidos;

    @FXML
    private TextField txtProdutoMaisVendido;

    @FXML
    private TextField txtVendasTotais;

    /**
     * Trata a ação do botão "Atualizar".
     * Busca os dados atualizados e preenche os campos de texto com as informações correspondentes.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoAtualizar(ActionEvent event) {
        Dados dados = buscarDados();

        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        String dataFormatada = formatter.format(dados.getDiaMaisVendas());

        txtFaturamento.setText("R$ " + String.valueOf(dados.getFaturamento()));
        txtClienteMaisCompras.setText(String.valueOf(dados.getIdClienteMaisCompras()) + " - " + dados.getNomeClienteMaisCompras()
                + " - " + String.valueOf(dados.getQuantidadePedidosClienteMaisCompras()));
        txtDiaMaisVendas.setText(dataFormatada + " - " + String.valueOf(dados.getQuantidadeVendasNoDia()));
        txtVendasTotais.setText(String.valueOf(dados.getQuantidadeVendasTotais()));
        txtProdutoMaisVendido.setText(String.valueOf(dados.getIdProdutoMaisVendido()) + " - " + dados.getNomeProdutoMaisVendido());
        txtMediaAvaliacoes.setText(String.format("%.2f", dados.getMediaAvaliacoes()));
        txtPrecoMedioPedidos.setText(String.format("%.2f", dados.getPrecoMedioPedidos()));
    }

    /**
     * Trata a ação do botão "Voltar".
     * Navega de volta para a tela principal dos funcionários.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoVoltar(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaPrincipalAdm");
    }

    /**
     * 
     * @param url parâmetro padrão do javafx
     * @param rb parâmetro padrão do javafx
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Método de inicialização
    }
}
