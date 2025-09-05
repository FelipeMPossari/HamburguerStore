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
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * Classe controladora da tela de cadstro de cliente.
 * Recebe e valida as informações inseridas pelo usuário
 * para cadastro de novo cliente.
 * 
 * @author Felipe
 */
public class TelaCadastroController implements Initializable, Comandos {
        
    @FXML
    private TextField txtTelefoneCadastro;

    @FXML
    private TextField txtCpfCadastro;

    @FXML
    private TextField txtEnderecoCadastro;

    @FXML
    private Button btnCadastrar;

    @FXML
    private Button btnVoltarLogin;

    @FXML
    private Label labelErroCadastro;

    @FXML
    private TextField txtConfirmeSenhaCadastro;

    @FXML
    private TextField txtNomeCadastro;

    @FXML
    private TextField txtSenhaCadastro;

    @FXML
    private TextField txtUsuarioCadastro;

    /**
     * Trata a ação do botão "Cadastrar".
     * Realiza a validação dos campos e, se válido, cadastra um novo cliente.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoCadastrar(ActionEvent event) {
        String usuario, senha, confirmeSenha, nome, endereco, cpf, telefone;

        usuario = txtUsuarioCadastro.getText();
        senha = txtSenhaCadastro.getText();
        confirmeSenha = txtConfirmeSenhaCadastro.getText();
        nome = txtNomeCadastro.getText();
        endereco = txtEnderecoCadastro.getText();
        telefone = txtTelefoneCadastro.getText();
        cpf = txtCpfCadastro.getText();
        
        if (endereco.equals("") || usuario.equals("") || cpf.equals("") || senha.equals("") || telefone.equals("") || confirmeSenha.equals("") || nome.equals("")) {
            labelErroCadastro.setText("Preencha todos os campos.");
        } else {
            if (!senha.equals(confirmeSenha)) {
                labelErroCadastro.setText("As senhas não coincidem.");
            } else {
                if (buscarUsuario(usuario)) {
                    labelErroCadastro.setText("O usuário utilizado já existe.");
                } else {
                    Cliente clienteNovo = new Cliente(nome, usuario, senha, "Cliente", cpf, telefone, endereco);
                    if (cadastrarUsuario(clienteNovo)) {
                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                        alert.setTitle("Sucesso");
                        alert.setContentText("Usuário cadastrado com sucesso");
                        alert.setHeaderText("Cadastro realizado");
                        if (alert.showAndWait() != null) {
                            txtUsuarioCadastro.setText("");
                            txtSenhaCadastro.setText("");
                            txtConfirmeSenhaCadastro.setText("");
                            txtNomeCadastro.setText("");
                            labelErroCadastro.setText("");
                            ProjetoHamburgueria.changeScreen("telaLogin");
                        }
                    }
                }
            }
        }
    }

    /**
     * Trata a ação do botão "Voltar".
     * Limpa os campos e retorna à tela de login.
     * 
     * @param event evento disparado pelo clique do botão
     */
    @FXML
    void acaoBotaoVoltarCadastro(ActionEvent event) {
        txtUsuarioCadastro.setText("");
        txtSenhaCadastro.setText("");
        txtConfirmeSenhaCadastro.setText("");
        txtNomeCadastro.setText("");
        labelErroCadastro.setText("");
        ProjetoHamburgueria.changeScreen("telaLogin");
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
