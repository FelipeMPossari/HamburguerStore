/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML2.java to edit this template
 */
package projetohamburgueria;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * Classe controladora da tela login, verifica os dados inseridos pelo usuário
 * para entrada no sistema e verifica o tipo de usuário que fez login
 *
 * @author Felipe
 */
public class TelaLoginController implements Initializable, Comandos {

    String Usuario, Senha;
    @FXML
    private Button btnCadastrar;

    @FXML
    private Button btnLogin;

    @FXML
    private Label labelMensagemErroLogin;

    @FXML
    private PasswordField txtSenha;

    @FXML
    private TextField txtUsuario;

    /**
     * Método que realiza ação do botão "Cadastrar", navega para
     * a tela de cadastro.
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoTelaCadastro(ActionEvent event) {
        ProjetoHamburgueria.changeScreen("telaCadastro");
    }
    
    /**
     * Método que realiza ação do botão "Entrar", verifica os dados
     * inseridos pelo usuário e navega para a tela respectiva ao tipo dele
     *
     * @param event evento disparado ao clicar no botão
     */
    @FXML
    void acaoBotaoLogin(ActionEvent event) {
        String senha, usuario, tipo;
        int id;
        usuario = txtUsuario.getText();
        senha = txtSenha.getText();
        id = fazerLogin(usuario, senha);
        tipo = buscarTipoUsuario(id);
        if (id == 0) {
            labelMensagemErroLogin.setText("Usuário e/ou senha incorreto(s)");
        } else {
            ProjetoHamburgueria.setIdUsuarioLogado(id);
            labelMensagemErroLogin.setText("");
            txtUsuario.setText("");
            txtSenha.setText("");
            if (tipo.equals("Administrador")) {
                ProjetoHamburgueria.changeScreen("telaPrincipalAdm");
            } else {
                ProjetoHamburgueria.changeScreen("telaPrincipalCliente");
            }
        }

    }
    
    /**
     * Método padrão do javafx
     *
     * @param url parâmetro padrão do javafx
     * @param rb parâmetro padrão do javafx
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO

    }

}
