package projetohamburgueria;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe que realiza conexão com o banco de dados usando o jdbc
 * 
 * @author Felipe
 */
public class ConexaoBanco {
    
    private static final String url = "jdbc:mysql://localhost:3306/hamburgueria";
    private static final String user = "root";
    private static final String senha = "Felipemateus1@";
    
    private static Connection conexao;
    public static final Connection getConexao(){
        try{
            if(conexao == null){
                conexao = DriverManager.getConnection(url, user, senha);
                return conexao;
            }else{
                return conexao;
            }
        } catch (SQLException ex) {
            System.out.println("Erro pra conectar no banco");
            return null;
        }
       
    }
}
