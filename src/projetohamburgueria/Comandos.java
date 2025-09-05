/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package projetohamburgueria;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Interface que realiza todas os comandos necessários no banco de dados.
 *
 * @author Felipes
 */
public interface Comandos {

    /**
     * Método genérico para cadastro de algo no banco de dados.
     * @param <T>
     * @param tabela tabela que deseja inserir informações
     * @param objeto objeto que possui informações para inserção no banco
     * @return retorna verdadeiro ou falso caso tenha sucesso na inserção
     */
    public default <T> boolean cadastrar(String tabela, T objeto) {
        switch (tabela) {
            case "Produto":
                Produto produto = (Produto) objeto;
                String sqlProduto = "INSERT INTO PRODUTO (NOME, DESCRICAO, PRECO, QUANTIDADE, TIPO) VALUES (?,?,?,?,?)";

                PreparedStatement ps = null;
                try {
                    ps = ConexaoBanco.getConexao().prepareStatement(sqlProduto);
                    ps.setString(1, produto.getNome());
                    ps.setString(2, produto.getDescricao());
                    ps.setDouble(3, produto.getPreco());
                    ps.setInt(4, produto.getQuantidade());
                    ps.setString(5, produto.getTipo());

                    ps.execute();

                } catch (SQLException ex) {
                    System.out.println("Não foi possível inserir produto");
                    return false;
                }
                return true;
            case "Pedido":
                Pedido pedido = (Pedido) objeto;
                String sqlPedido = "INSERT INTO PEDIDO (PRECO, DATA, AVALIACAO, COMENTARIO, ESTADO, IDCLIENTE) VALUES (?,?,?,?,?,?)";

                PreparedStatement ps1 = null;
                try {
                    ps1 = ConexaoBanco.getConexao().prepareStatement(sqlPedido);
                    ps1.setDouble(1, pedido.getPreco());
                    ps1.setDate(2, pedido.getData());
                    ps1.setInt(3, pedido.getAvaliacao());
                    ps1.setString(4, pedido.getComentario());
                    ps1.setString(5, pedido.getEstado());
                    ps1.setInt(6, pedido.getIdCliente());

                    ps1.execute();

                } catch (SQLException ex) {
                    System.out.println("Não foi possível inserir produto");
                    return false;
                }
                return true;
            case "ProdutoPedido":
                ProdutoPedido produtoPedido = (ProdutoPedido) objeto;
                String sqlProdutoPedido = "INSERT INTO PRODUTOPEDIDO (QUANTIDADE, IDPEDIDO, IDPRODUTO) VALUES (?,?,?)";

                PreparedStatement ps2 = null;
                try {
                    ps2 = ConexaoBanco.getConexao().prepareStatement(sqlProdutoPedido);
                    ps2.setInt(1, produtoPedido.getQuantidade());
                    ps2.setInt(2, produtoPedido.getIdPedido());
                    ps2.setInt(3, produtoPedido.getIdProduto());

                    ps2.execute();

                } catch (SQLException ex) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }
    
    /**
     * Método que busca os dados da hamburgueria no banco 
     * @return retorna objeto de Dados
     */
    public default Dados buscarDados() {
        Dados dados = new Dados();
        String sql = "SELECT \n"
                + "    (SELECT SUM(preco) FROM pedido WHERE estado = 'Finalizado') AS faturamento,\n"
                + "    (SELECT idcliente FROM pedido WHERE estado = 'Finalizado' GROUP BY idcliente ORDER BY COUNT(*) DESC LIMIT 1) AS idcliente,\n"
                + "    (SELECT COUNT(*) FROM pedido WHERE estado = 'Finalizado' AND idcliente = \n"
                + "        (SELECT idcliente FROM pedido WHERE estado = 'Finalizado' GROUP BY idcliente ORDER BY COUNT(*) DESC LIMIT 1)) AS quantidadecompras,\n"
                + "    (SELECT nome FROM usuario WHERE id = \n"
                + "        (SELECT idcliente FROM pedido WHERE estado = 'Finalizado' GROUP BY idcliente ORDER BY COUNT(*) DESC LIMIT 1)) AS nomecliente,\n"
                + "    (SELECT data FROM pedido WHERE estado = 'Finalizado' GROUP BY data ORDER BY COUNT(*) DESC LIMIT 1) AS diamaisvendas,\n"
                + "    (SELECT COUNT(*) FROM pedido WHERE estado = 'Finalizado' AND data = \n"
                + "        (SELECT data FROM pedido WHERE estado = 'Finalizado' GROUP BY data ORDER BY COUNT(*) DESC LIMIT 1)) AS quantidadepedidosnodia,\n"
                + "    (SELECT COUNT(*) FROM pedido WHERE estado = 'Finalizado') AS quantidadepedidostotal,\n"
                + "    (SELECT AVG(avaliacao) FROM pedido WHERE estado = 'Finalizado') AS mediaavaliacoes,\n"
                + "    (SELECT AVG(preco) FROM pedido WHERE estado = 'Finalizado') AS mediaprecopedidos,\n"
                + "    (SELECT idproduto FROM produtopedido GROUP BY idproduto ORDER BY SUM(quantidade) DESC LIMIT 1) AS idproduto,\n"
                + "    (SELECT nome FROM produto WHERE id = \n"
                + "        (SELECT idproduto FROM produtopedido GROUP BY idproduto ORDER BY SUM(quantidade) DESC LIMIT 1)) AS nomeproduto;\n"
                + "";

        PreparedStatement ps = null;
        try {
            ps = ConexaoBanco.getConexao().prepareStatement(sql);
            ResultSet retorno = ps.executeQuery();

            if (retorno.next()) {
                dados.setFaturamento(retorno.getDouble("faturamento"));
                dados.setIdClienteMaisCompras(retorno.getInt("idcliente"));
                dados.setIdClienteMaisCompras(retorno.getInt("idcliente"));
                dados.setNomeClienteMaisCompras(retorno.getString("nomecliente"));
                dados.setQuantidadePedidosClienteMaisCompras(retorno.getInt("quantidadecompras"));
                dados.setDiaMaisVendas(retorno.getDate("diamaisvendas"));
                dados.setQuantidadeVendasNoDia(retorno.getInt("quantidadepedidosnodia"));
                dados.setQuantidadeVendasTotais(retorno.getInt("quantidadepedidostotal"));
                dados.setMediaAvaliacoes(retorno.getDouble("mediaavaliacoes"));
                dados.setPrecoMedioPedidos(retorno.getDouble("mediaprecopedidos"));
                dados.setIdProdutoMaisVendido(retorno.getInt("idproduto"));
                dados.setNomeProdutoMaisVendido(retorno.getString("nomeproduto"));
            }
        } catch (SQLException ex) {
            return dados;
        }
        return dados;
    }
    
    /**
     * Método que busca o ID do último pedido feito
     * @return retorna o id para que seja usado na inserção
     * da tabela "produtopedido".
     */
    public default int buscarIdUltimoPedido() {
        int id = 0;
        String sql = "SELECT ID FROM PEDIDO ORDER BY ID DESC LIMIT 1";
        PreparedStatement ps = null;
        try {
            ps = ConexaoBanco.getConexao().prepareStatement(sql);
            ResultSet retorno = ps.executeQuery();

            if (retorno.next()) {
                id = retorno.getInt("id");
            }
        } catch (SQLException ex) {
            return 0;
        }
        return id;
    }
    
    /**
     * Método para exclusão de algum registro do banco de dados
     * @param id id do registro a ser excluído
     * @param tabela tabela que deseja realizar a exclusão
     * @return retorna verdadeiro ou falso caso consiga realizar a exclusão
     */
    public default boolean excluir(int id, String tabela) {
        switch (tabela) {
            case "Produto":
                String sql = "DELETE FROM PRODUTO WHERE ID = ?";
                PreparedStatement ps = null;
                try {
                    ps = ConexaoBanco.getConexao().prepareStatement(sql);
                    ps.setInt(1, id);
                    ps.execute();

                } catch (SQLException ex) {
                    return false;
                }
                return true;
        }
        return false;
    }
    
    /**
     * Método genérico para alteração de algo no banco de dados
     * @param <T>
     * @param id do registro
     * @param tabela tabela que deseja realizar a alteração
     * @param objeto objeto genérico com as novas informações
     * @return retorna verdadeiro ou falso caso consiga realizar alteração
     */
    public default <T> boolean alterar(int id, String tabela, T objeto) {
        switch (tabela) {
            case "Produto":
                Produto produto = (Produto) objeto;
                String sql = "UPDATE PRODUTO SET NOME = ?, DESCRICAO = ?, PRECO = ?, QUANTIDADE = ?, TIPO = ? WHERE ID = ?";
                PreparedStatement ps = null;
                try {
                    ps = ConexaoBanco.getConexao().prepareStatement(sql);
                    ps.setString(1, produto.getNome());
                    ps.setString(2, produto.getDescricao());
                    ps.setDouble(3, produto.getPreco());
                    ps.setInt(4, produto.getQuantidade());
                    ps.setString(5, produto.getTipo());
                    ps.setInt(6, id);

                    ps.execute();
                } catch (SQLException ex) {
                    return false;
                }
                return true;

        }
        return false;
    }
    
    /**
     * Método para alterar Avaliação do pedido finalizado
     * @param id id do pedido
     * @param avaliacao avaliação do cliente para cadastro
     * @return retorna verdadeiro ou falso caso consiga realizar alteração
     */
    public default boolean alterarAvaliacaoPedido(int id, int avaliacao) {
        String sql = "UPDATE PEDIDO SET AVALIACAO = ? WHERE ID = ?";
        PreparedStatement ps = null;
        try {
            ps = ConexaoBanco.getConexao().prepareStatement(sql);
            ps.setInt(1, avaliacao);
            ps.setInt(2, id);

            ps.execute();
        } catch (SQLException ex) {
            return false;
        }
        return true;
    }
    
    /**
     * Método que altera estado do pedido
     * @param pedido objeto de Pedido com as informações necessárias para alteração
     * @return retona verdadeiro ou falso caso consiga realizar alteração
     */
    public default boolean alterarEstadoPedido(Pedido pedido) {
        if (pedido.getEstado().equals("Ativo")) {
            String sql = "UPDATE PEDIDO SET ESTADO = 'Em Andamento' WHERE ID = ?";
            PreparedStatement ps = null;
            try {
                ps = ConexaoBanco.getConexao().prepareStatement(sql);
                ps.setInt(1, pedido.getId());

                ps.execute();
            } catch (SQLException ex) {
                return false;
            }
            return true;
        } else {
            String sql = "UPDATE PEDIDO SET ESTADO = 'Finalizado' WHERE ID = ?";
            PreparedStatement ps = null;
            try {
                ps = ConexaoBanco.getConexao().prepareStatement(sql);
                ps.setInt(1, pedido.getId());

                ps.execute();
            } catch (SQLException ex) {
                return false;
            }
            return true;
        }
    }
    
    /**
     * Método que busca endereco do cliente que realizou o pedido
     * @param idcliente id do cliente que realizou o pedido
     * @return retorna uma string com o nome e endereço do cliente
     */
    public default String buscarEndereco(int idcliente) {
        String endereco = "", nome = "", nomeEndereco;
        String sql = "SELECT ENDERECO, NOME FROM USUARIO WHERE ID = ?";
        PreparedStatement ps = null;
        try {
            ps = ConexaoBanco.getConexao().prepareStatement(sql);
            ps.setInt(1, idcliente);
            ResultSet retorno = ps.executeQuery();

            while (retorno.next()) {
                endereco = retorno.getString("endereco");
                nome = retorno.getString("nome");
            }
        } catch (SQLException ex) {
            return "";
        }
        nomeEndereco = nome + " - " + endereco;
        return nomeEndereco;
    }
    
    /**
     * Método genérico para buscar registros de alguma tabela do banco de dados
     * @param tabela tabela que deseja buscar registros
     * @return retorna uma lista de wildcard pois é um método genérico
     */
    public default List<?> listar(String tabela) {
        List<?> listaErro = null;
        switch (tabela) {
            case "Produto":
                List<Produto> listaProdutos = new ArrayList<>();
                String sql = "SELECT * FROM PRODUTO";
                PreparedStatement ps = null;
                try {
                    ps = ConexaoBanco.getConexao().prepareStatement(sql);
                    ResultSet retorno = ps.executeQuery();

                    while (retorno.next()) {
                        Produto produto = new Produto();
                        produto.setId(retorno.getInt("id"));
                        produto.setNome(retorno.getString("nome"));
                        produto.setPreco(retorno.getDouble("preco"));
                        produto.setQuantidade(retorno.getInt("quantidade"));
                        produto.setTipo(retorno.getString("tipo"));
                        produto.setDescricao(retorno.getString("descricao"));
                        listaProdutos.add(produto);
                    }
                } catch (SQLException ex) {
                    return listaProdutos;
                }
                return listaProdutos;

            case "PedidosAtivos":
                List<Pedido> listaPedidosAtivos = new ArrayList<>();
                String sql1 = "SELECT * FROM PEDIDO WHERE IDCLIENTE = ? AND ESTADO = 'Ativo'";
                PreparedStatement ps1 = null;
                try {
                    ps1 = ConexaoBanco.getConexao().prepareStatement(sql1);
                    ps1.setInt(1, ProjetoHamburgueria.idUsuarioLogado);
                    ResultSet retorno = ps1.executeQuery();

                    while (retorno.next()) {
                        Pedido pedido = new Pedido();
                        pedido.setId(retorno.getInt("id"));
                        pedido.setPreco(retorno.getDouble("preco"));
                        pedido.setComentario(retorno.getString("comentario"));
                        pedido.setAvaliacao(retorno.getInt("avaliacao"));
                        pedido.setData(retorno.getDate("data"));
                        pedido.setEstado(retorno.getString("estado"));
                        listaPedidosAtivos.add(pedido);
                    }
                } catch (SQLException ex) {
                    return listaPedidosAtivos;
                }
                return listaPedidosAtivos;

            case "PedidosEmAndamento":
                List<Pedido> listaPedidosEmAndamento = new ArrayList<>();
                String sql2 = "SELECT * FROM PEDIDO WHERE IDCLIENTE = ? AND ESTADO = 'Em Andamento'";
                PreparedStatement ps2 = null;
                try {
                    ps2 = ConexaoBanco.getConexao().prepareStatement(sql2);
                    ps2.setInt(1, ProjetoHamburgueria.idUsuarioLogado);
                    ResultSet retorno = ps2.executeQuery();

                    while (retorno.next()) {
                        Pedido pedido = new Pedido();
                        pedido.setId(retorno.getInt("id"));
                        pedido.setPreco(retorno.getDouble("preco"));
                        pedido.setComentario(retorno.getString("comentario"));
                        pedido.setAvaliacao(retorno.getInt("avaliacao"));
                        pedido.setData(retorno.getDate("data"));
                        pedido.setEstado(retorno.getString("estado"));
                        listaPedidosEmAndamento.add(pedido);
                    }
                } catch (SQLException ex) {
                    return listaPedidosEmAndamento;
                }
                return listaPedidosEmAndamento;

            case "PedidosFinalizados":
                List<Pedido> listaPedidosFinalizados = new ArrayList<>();
                String sql3 = "SELECT * FROM PEDIDO WHERE IDCLIENTE = ? AND ESTADO = 'Finalizado'";
                PreparedStatement ps3 = null;
                try {
                    ps3 = ConexaoBanco.getConexao().prepareStatement(sql3);
                    ps3.setInt(1, ProjetoHamburgueria.idUsuarioLogado);
                    ResultSet retorno = ps3.executeQuery();

                    while (retorno.next()) {
                        Pedido pedido = new Pedido();
                        pedido.setId(retorno.getInt("id"));
                        pedido.setPreco(retorno.getDouble("preco"));
                        pedido.setComentario(retorno.getString("comentario"));
                        pedido.setAvaliacao(retorno.getInt("avaliacao"));
                        pedido.setData(retorno.getDate("data"));
                        pedido.setEstado(retorno.getString("estado"));
                        listaPedidosFinalizados.add(pedido);
                    }
                } catch (SQLException ex) {
                    return listaPedidosFinalizados;
                }
                return listaPedidosFinalizados;

            case "PedidosAtivosAdm":
                List<Pedido> listaPedidosAtivosAdm = new ArrayList<>();
                String sql4 = "SELECT * FROM PEDIDO WHERE ESTADO = 'Ativo'";
                PreparedStatement ps4 = null;
                try {
                    ps4 = ConexaoBanco.getConexao().prepareStatement(sql4);
                    ResultSet retorno = ps4.executeQuery();

                    while (retorno.next()) {
                        Pedido pedido = new Pedido();
                        pedido.setId(retorno.getInt("id"));
                        pedido.setPreco(retorno.getDouble("preco"));
                        pedido.setComentario(retorno.getString("comentario"));
                        pedido.setAvaliacao(retorno.getInt("avaliacao"));
                        pedido.setData(retorno.getDate("data"));
                        pedido.setEstado(retorno.getString("estado"));
                        pedido.setIdCliente(retorno.getInt("idcliente"));
                        listaPedidosAtivosAdm.add(pedido);
                    }
                } catch (SQLException ex) {
                    return listaPedidosAtivosAdm;
                }
                return listaPedidosAtivosAdm;

            case "PedidosEmAndamentoAdm":
                List<Pedido> listaPedidosEmAndamentoAdm = new ArrayList<>();
                String sql5 = "SELECT * FROM PEDIDO WHERE ESTADO = 'Em Andamento'";
                PreparedStatement ps5 = null;
                try {
                    ps5 = ConexaoBanco.getConexao().prepareStatement(sql5);
                    ResultSet retorno = ps5.executeQuery();

                    while (retorno.next()) {
                        Pedido pedido = new Pedido();
                        pedido.setId(retorno.getInt("id"));
                        pedido.setPreco(retorno.getDouble("preco"));
                        pedido.setComentario(retorno.getString("comentario"));
                        pedido.setAvaliacao(retorno.getInt("avaliacao"));
                        pedido.setData(retorno.getDate("data"));
                        pedido.setEstado(retorno.getString("estado"));
                        pedido.setIdCliente(retorno.getInt("idcliente"));
                        listaPedidosEmAndamentoAdm.add(pedido);
                    }
                } catch (SQLException ex) {
                    return listaPedidosEmAndamentoAdm;
                }
                return listaPedidosEmAndamentoAdm;

            case "PedidosFinalizadosAdm":
                List<Pedido> listaPedidosFinalizadosAdm = new ArrayList<>();
                String sql6 = "SELECT * FROM PEDIDO WHERE ESTADO = 'Finalizado'";
                PreparedStatement ps6 = null;
                try {
                    ps6 = ConexaoBanco.getConexao().prepareStatement(sql6);
                    ResultSet retorno = ps6.executeQuery();

                    while (retorno.next()) {
                        Pedido pedido = new Pedido();
                        pedido.setId(retorno.getInt("id"));
                        pedido.setPreco(retorno.getDouble("preco"));
                        pedido.setComentario(retorno.getString("comentario"));
                        pedido.setAvaliacao(retorno.getInt("avaliacao"));
                        pedido.setData(retorno.getDate("data"));
                        pedido.setEstado(retorno.getString("estado"));
                        pedido.setIdCliente(retorno.getInt("idcliente"));
                        listaPedidosFinalizadosAdm.add(pedido);
                    }
                } catch (SQLException ex) {
                    return listaPedidosFinalizadosAdm;
                }
                return listaPedidosFinalizadosAdm;

        }
        return listaErro;
    }
    
    /**
     * Método que busca as informações dos produtos que fazem parte do pedido
     * @param listaIds lista de id's dos produtos que fazem parte do pedido
     * @return retorna uma lista de Produto com as informações dos rescpectivos produtos
     */
    public default List<Produto> buscarProdutos(List<ProdutoListagemPedido> listaIds) {
        List<Produto> listaProdutos = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT * FROM PRODUTO WHERE ID IN (");
        int k = 0;
        for (int i = 0; i < listaIds.size(); i++) {
            query.append("?");
            if (i < listaIds.size() - 1) {
                query.append(",");
            }
        }
        query.append(")");

        String sql = String.valueOf(query);
        PreparedStatement ps = null;
        try {
            ps = ConexaoBanco.getConexao().prepareStatement(sql);

            for (int i = 0; i < listaIds.size(); i++) {
                ps.setInt(i + 1, listaIds.get(i).getId());
            }

            ResultSet retorno = ps.executeQuery();

            while (retorno.next()) {
                Produto produto = new Produto();
                produto.setNome(retorno.getString("nome"));
                produto.setQuantidade(listaIds.get(k).getQuantidade());
                produto.setDescricao(retorno.getString("descricao"));
                produto.setTipo(retorno.getString("tipo"));
                produto.setPreco(retorno.getDouble("preco"));
                listaProdutos.add(produto);
                k++;
            }
        } catch (SQLException ex) {
            return listaProdutos;
        }

        return listaProdutos;
    }
    
     /**
     * Método que busca os id's dos produtos que fazem parte do pedido
     * @param idPedido id do pedido a ser buscado
     * @return retorna uma lista de ProdutoPedido com todos os produtos e suas quantidades naquele pedido
     */
    public default List<ProdutoPedido> buscarProdutosPedido(int idPedido) {
        List<ProdutoPedido> listaProdutosPedido = new ArrayList<>();
        String sql = "SELECT * FROM PRODUTOPEDIDO WHERE IDPEDIDO = ?";
        PreparedStatement ps = null;
        try {
            ps = ConexaoBanco.getConexao().prepareStatement(sql);
            ps.setInt(1, idPedido);
            ResultSet retorno = ps.executeQuery();

            while (retorno.next()) {
                ProdutoPedido produtoPedido = new ProdutoPedido();
                produtoPedido.setIdProduto(retorno.getInt("idProduto"));
                produtoPedido.setQuantidade(retorno.getInt("quantidade"));
                listaProdutosPedido.add(produtoPedido);
            }
        } catch (SQLException ex) {
            return listaProdutosPedido;
        }
        return listaProdutosPedido;
    }

     /**
     * Método que busca o tipo de usuário que logou
     * @param id do usuário que realizou login
     * @return retorna o tipo do usuário que logou
     */
    public default String buscarTipoUsuario(int id) {
        String sql = "SELECT TIPO FROM USUARIO WHERE ID = ?";
        String tipo;
        PreparedStatement ps = null;
        try {
            ps = ConexaoBanco.getConexao().prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet resultado = ps.executeQuery();
            if (resultado.next()) {
                tipo = resultado.getString("Tipo");
                return tipo;
            } else {
                return "";
            }
        } catch (SQLException ex) {
            return "";
        }
    }
    
    
     /**
     * Método que realiza cadstro de novo cliente no banco de dados
     * @param usuario objeto de Cliente com as informações para cadastro
     * @return retorna verdadeiro ou falso caso consiga realizar o cadastro
     */
    public default boolean cadastrarUsuario(Cliente usuario) {
        String sql = "INSERT INTO USUARIO (NOME, TIPO, USUARIO, SENHA, CPF, ENDERECO, TELEFONE) VALUES (?,?,?,?,?,?,?)";
        PreparedStatement ps = null;
        try {
            ps = ConexaoBanco.getConexao().prepareStatement(sql);
            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getTipo());
            ps.setString(3, usuario.getUsuario());
            ps.setString(4, usuario.getSenha());
            ps.setString(5, usuario.getCpf());
            ps.setString(6, usuario.getEndereco());
            ps.setString(7, usuario.getTelefone());

            ps.execute();
            return true;

        } catch (SQLException ex) {
            return false;
        }
    }
    
     /**
     * Método que recebe usuario e senha e verifica se existe
     * algum usuário que corresponde a essas informações
     * @param usuario usuario para login no sistema
     * @param senha senha para login no sistema
     * @return retorna o id do usuário que logou no sistema ou 0 caso não encontre
     */
    public default int fazerLogin(String usuario, String senha) {
        int id;
        String sql = "SELECT ID FROM USUARIO WHERE USUARIO = ? AND SENHA = ? ";
        PreparedStatement ps = null;
        try {
            ps = ConexaoBanco.getConexao().prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, senha);
            ResultSet resultado = ps.executeQuery();
            if (resultado.next()) {
                return id = resultado.getInt("id");
            } else {
                return 0;
            }

        } catch (SQLException ex) {
            System.out.println("Cadastro não encontrado");
            return 0;
        }
    }

     /**
     * Método que recebe o usuário do cadastro e verifica
     * se existe algum registro no banco com esse nome de usuário
     * @param usuario usuario usado no cadastro de novo cliente
     * @return retorna 0 caso nenhum registro possua esse nome de usuário
     * retorna 1 caso já existe algum registro com esse nome de usuário
     */
    public default boolean buscarUsuario(String usuario) {
        String sql = "SELECT NOME FROM USUARIO WHERE USUARIO = ?";
        PreparedStatement ps = null;
        try {
            ps = ConexaoBanco.getConexao().prepareStatement(sql);
            ps.setString(1, usuario);
            ResultSet existe = ps.executeQuery();
            if (existe.next()) {
                return true;
            } else {
                return false;
            }

        } catch (SQLException ex) {
            System.out.println("Usuário não encontrado");
            return false;
        }

    }
}
