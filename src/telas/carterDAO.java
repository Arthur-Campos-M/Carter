/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package telas;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JOptionPane;
/**
 *
 * @author Arthur
 */
public class carterDAO {
   Connection conn;
   PreparedStatement st;
   ResultSet rs; 
    
    public boolean conectar() {
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/carter", "root", "Ecg5ee30@");
        return true;
        } catch (ClassNotFoundException | SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
            return false;   
    }
    }
    
    public carterDAO(){
    conectar();
}
            
   
    public int cadastrarProdutos(dadosProdutos produto) {
    int status;
    
    try{
       st = conn.prepareStatement("INSERT INTO produtos (nome_produto, quantidade_tamanho_p, quantidade_tamanho_m, quantidade_tamanho_g, quantidade_tamanho_gg, preco, categoria, cor) VALUES(?,?,?,?,?,?,?,?)");
       st.setString(1, produto.getNomeProduto());
       st.setInt(2, produto.getQuantidadeTamanhoP());
       st.setInt(3, produto.getQuantidadeTamanhoM());
       st.setInt(4, produto.getQuantidadeTamanhoG());
       st.setInt(5, produto.getQuantidadeTamanhoGG());
       st.setString(6, produto.getPreco());
       st.setString(7, produto.getCategoria());
       st.setString(8, produto.getCor());
       status = st.executeUpdate();
       return status;
    } catch (SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
            return ex.getErrorCode();
        }
    }
    
    public int cadastrarUsuarios(dadosUsuarios usuario) {
    int status;
    
    try{
       st = conn.prepareStatement("INSERT INTO usuarios (nome, cpf, e_mail, telefone, dataDeNascimento, senha) VALUES(?,?,?,?,?,?)");
       st.setString(1, usuario.getNome());
       st.setString(2, usuario.getCpf());
       st.setString(3, usuario.getEmail());
       st.setString(4, usuario.getTelefone()); 
       st.setString(5, usuario.getDataNascimento());
       st.setString(6, usuario.getSenha());
       status = st.executeUpdate();
       return status;
    } catch (SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
            return ex.getErrorCode();
        }
    }
    
    public int cadastrarFuncionarios(dadosFuncionarios funcionario) {
    int status;
    
    try{
       st = conn.prepareStatement("INSERT INTO funcionarios (nome, email, telefone, dataNascimento, cpf, rg, sexo, estadoCivil, cep, endereco, setor, salario, dataAdmissao, tipo, senha) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
       st.setString(1, funcionario.getNome());
       st.setString(2, funcionario.getEmail());
       st.setString(3, funcionario.getTelefone()); 
       st.setString(4, funcionario.getDataNascimento());
       st.setString(5, funcionario.getCpf());
       st.setString(6, funcionario.getRg());
       st.setString(7, funcionario.getSexo());
       st.setString(8, funcionario.getEstadoCivil());
       st.setString(9, funcionario.getCep());
       st.setString(10, funcionario.getEndereco()); 
       st.setString(11, funcionario.getSetor());
       st.setDouble(12, funcionario.getSalario());
       st.setString(13, funcionario.getDataAdmissao());
       st.setString(14, funcionario.getTipo());
       st.setString(15, funcionario.getSenha());
       status = st.executeUpdate();
       return status;
    } catch (SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
            return ex.getErrorCode();
        }
    }
    
    public int salvarCartao(dadosCartoesSalvos cartao) {
    int status;
    
    try{
       st = conn.prepareStatement("INSERT INTO cartoes_salvos (numero_cartao, nome_cartao, validade, cvv) VALUES(?,?,?,?)");
       st.setString(1, cartao.getNumeroCartao());
       st.setString(2, cartao.getNomeCartao());
       st.setString(3, cartao.getValidade());
       st.setString(4, cartao.getCvv()); 
       status = st.executeUpdate();
       return status;
    } catch (SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
            return ex.getErrorCode();
        }
    }
    
    public int cadastrarCompras(dadosCompras compra) {
    int status;
    try{
       st = conn.prepareStatement("INSERT INTO compras (usuario_id, produto_id, preco_total) VALUES(?,?,?)");
       st.setInt(1, compra.getUsuarioId());
       st.setInt(2, compra.getProdutoId());
       st.setString(3, compra.getPreco());
       status = st.executeUpdate();
       return status;
    } catch (SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
            return ex.getErrorCode();
        }    
    }
    
    public ArrayList<dadosProdutos> listarProdutos(){
        try{
          
           st = conn.prepareStatement("SELECT * FROM produtos");
           rs = st.executeQuery();
           
           ArrayList<dadosProdutos> listaProdutos = new ArrayList<>();
           
           while(rs.next()) {
               dadosProdutos produto = new dadosProdutos();
               produto.setId(rs.getInt("idProdutos"));
               produto.setNomeProduto(rs.getString("nome_produto"));
               produto.setQuantidadeTamanhoP(rs.getInt("quantidade_tamanho_p"));
               produto.setQuantidadeTamanhoM(rs.getInt("quantidade_tamanho_m"));
               produto.setQuantidadeTamanhoG(rs.getInt("quantidade_tamanho_g"));
               produto.setQuantidadeTamanhoGG(rs.getInt("quantidade_tamanho_gg"));
               produto.setPreco(rs.getString("preco"));
               produto.setCategoria(rs.getString("categoria"));
               produto.setCor(rs.getString("cor"));

               listaProdutos.add(produto);               
           }
           return listaProdutos;
      }  catch (Exception e) {
                    return null;
                }
            
    }
    
    public ArrayList<dadosUsuarios> listarUsuarios(){
        try{
          
           st = conn.prepareStatement("SELECT * FROM usuarios");
           rs = st.executeQuery();
           
           ArrayList<dadosUsuarios> listaUsuarios = new ArrayList<>();
           
           while(rs.next()) {
               dadosUsuarios usuario = new dadosUsuarios();
               usuario.setId(rs.getInt("idUsuarios"));
               usuario.setNome(rs.getString("nome"));
               usuario.setCpf(rs.getString("cpf"));
               usuario.setEmail(rs.getString("e_mail"));
               usuario.setTelefone(rs.getString("telefone"));
               usuario.setDataNascimento(rs.getString("dataDeNascimento"));
               usuario.setSenha(rs.getString("senha"));

               listaUsuarios.add(usuario);               
           }
           return listaUsuarios;
      }  catch (Exception e) {
                    return null;
                } 
    }
    
    public ArrayList<dadosFuncionarios> listarFuncionarios(){
        try{
          
           st = conn.prepareStatement("SELECT * FROM funcionarios");
           rs = st.executeQuery();
           
           ArrayList<dadosFuncionarios> listaFuncionarios = new ArrayList<>();
           
           while(rs.next()) {
               dadosFuncionarios funcionario = new dadosFuncionarios();
               funcionario.setId(rs.getInt("id"));
               funcionario.setNome(rs.getString("nome"));
               funcionario.setEmail(rs.getString("email"));
               funcionario.setTelefone(rs.getString("telefone"));
               funcionario.setDataNascimento(rs.getString("dataNascimento"));
               funcionario.setCpf(rs.getString("cpf"));
               funcionario.setRg(rs.getString("rg"));
               funcionario.setSexo(rs.getString("sexo"));
               funcionario.setEstadoCivil(rs.getString("estadoCivil"));
               funcionario.setCep(rs.getString("cep"));
               funcionario.setEndereco(rs.getString("endereco"));
               funcionario.setSetor(rs.getString("setor"));
               funcionario.setSalario(rs.getDouble("salario"));
               funcionario.setDataAdmissao(rs.getString("dataAdmissao"));
               funcionario.setTipo(rs.getString("tipo"));
               funcionario.setSenha(rs.getString("senha"));

               listaFuncionarios.add(funcionario);               
           }
           return listaFuncionarios;
      }  catch (Exception e) {
                    return null;
                } 
    }
    
    public ArrayList<dadosCartoesSalvos> listarCartoes(){
        try{
          
           st = conn.prepareStatement("SELECT * FROM cartoes_salvos");
           rs = st.executeQuery();
           
           ArrayList<dadosCartoesSalvos> listaCartoes = new ArrayList<>();
           
           while(rs.next()) {
               dadosCartoesSalvos cartao = new dadosCartoesSalvos();
               cartao.setId(rs.getInt("id"));
               cartao.setNumeroCartao(rs.getString("numero_cartao"));
               cartao.setNomeCartao(rs.getString("nome_cartao"));
               cartao.setValidade(rs.getString("validade"));
               cartao.setCvv(rs.getString("cvv"));

               listaCartoes.add(cartao);               
           }
           return listaCartoes;
      }  catch (Exception e) {
                    return null;
                } 
    }
    
    public ArrayList<dadosCompras> listarCompras(){
        try{
          
           st = conn.prepareStatement("SELECT * FROM compras");
           rs = st.executeQuery();
           
           ArrayList<dadosCompras> listaCompras = new ArrayList<>();
           
           while(rs.next()) {
               dadosCompras compra = new dadosCompras();
               compra.setId(rs.getInt("id"));
               compra.setUsuarioId(rs.getInt("usuario_id"));
               compra.setProdutoId(rs.getInt("produto_id"));
               compra.setPreco(rs.getString("preco_total"));

               listaCompras.add(compra);               
           }
           return listaCompras;
      }  catch (Exception e) {
                    return null;
                } 
    }
    
    public boolean logarUsuario(String email, String senha){
    try {
        String sql = "SELECT * FROM usuarios WHERE e_mail = ? AND senha = ?";
        st = conn.prepareStatement(sql);
        st.setString(1, email);
        st.setString(2, senha);

        rs = st.executeQuery();

        if (rs.next()) {
            return true;  
        } else {
            JOptionPane.showMessageDialog(null, "E-mail ou senha incorretos!");
            return false;
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao logar: " + e.getMessage());
        return false;
    }
}
    
    public boolean logarFuncionario(String email, String senha){
        try{
        String sql = "SELECT * FROM funcionarios WHERE email = ? AND senha = ?";
        st = conn.prepareStatement(sql);
        st.setString(1, email);
        st.setString(2, senha);

        rs = st.executeQuery();

        if (rs.next()) {
            return true;  
        } else {
            JOptionPane.showMessageDialog(null, "E-mail ou senha incorretos!");
            return false;
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao logar: " + e.getMessage());
        return false;
    }
    }
    
    public dadosUsuarios buscarUsuarios(String email) {
    try {
        String sql = "SELECT * FROM usuarios WHERE e_mail = ?";
        st = conn.prepareStatement(sql);
        st.setString(1, email);
        rs = st.executeQuery();

        if (rs.next()) {
            dadosUsuarios usuario = new dadosUsuarios();
            usuario.setId(rs.getInt("idUsuarios"));
            usuario.setNome(rs.getString("nome"));
            usuario.setCpf(rs.getString("cpf"));
            usuario.setEmail(rs.getString("e_mail"));
            usuario.setTelefone(rs.getString("telefone"));
            usuario.setDataNascimento(rs.getString("dataDeNascimento"));
            usuario.setSenha(rs.getString("senha"));
            return usuario;
        }

        return null; 

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao buscar usuário: " + e.getMessage());
        return null;
    }
}
    
    public void reduzirEstoquePorTamanho(int produtoId, String tamanho) throws SQLException, Exception {

    String coluna = "";
    switch (tamanho.toUpperCase()) {
        case "P": coluna = "quantidade_tamanho_p"; break;
        case "M": coluna = "quantidade_tamanho_m"; break;
        case "G": coluna = "quantidade_tamanho_g"; break;
        case "GG": coluna = "quantidade_tamanho_gg"; break;
        default:
            throw new Exception("Tamanho inválido!");
    }

    String sqlSelect = "SELECT " + coluna + " FROM produtos WHERE idProdutos = ?";
    st = conn.prepareStatement(sqlSelect);
    st.setInt(1, produtoId);
    rs = st.executeQuery();

    if (!rs.next()) {
        throw new Exception("Produto não encontrado!");
    }

    int atual = rs.getInt(coluna);

    if (atual <= 0) {
        throw new Exception("Sem estoque para o tamanho " + tamanho);
    }

    String sqlUpdate = "UPDATE produtos SET " + coluna + " = " + coluna + " - 1 WHERE idProdutos = ?";
    st = conn.prepareStatement(sqlUpdate);
    st.setInt(1, produtoId);
    st.executeUpdate();

    deletarProdutoSeEsgotado(produtoId);
}
    
    public void deletarProdutoSeEsgotado(int produtoId) throws SQLException {
    String sql = "SELECT quantidade_tamanho_p, quantidade_tamanho_m, quantidade_tamanho_g, quantidade_tamanho_gg FROM produtos WHERE idProdutos = ?";

    st = conn.prepareStatement(sql);
    st.setInt(1, produtoId);
    rs = st.executeQuery();

    if (rs.next()) {
        int p = rs.getInt("quantidade_tamanho_p");
        int m = rs.getInt("quantidade_tamanho_m");
        int g = rs.getInt("quantidade_tamanho_g");
        int gg = rs.getInt("quantidade_tamanho_gg");

        if (p == 0 && m == 0 && g == 0 && gg == 0) {
            PreparedStatement pstDel =
                conn.prepareStatement("DELETE FROM produtos WHERE idProdutos = ?");
            pstDel.setInt(1, produtoId);
            pstDel.executeUpdate();
        }
    }
}
    
}
