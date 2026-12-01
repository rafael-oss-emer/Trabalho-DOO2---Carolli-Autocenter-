/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.dao;

import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;
import edu.udesc.rafaelco.ericof.modelo.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ossem
 */
public class ProdutoDAO implements IProdutoDAO{
    
    @Override
    public boolean cadastrarProduto(Produto pCadastro) {
        Connection conn = Conexao.conectar();
        
        String sql = "INSERT INTO produtos (nome,tamanho,categoria,descricao,quantidade,valor) VALUES(?, ?, ?, ?, ?, ?);";
        PreparedStatement pstmt;
        
        try {   
            pstmt = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
        
            pstmt.setString(1,pCadastro.getNome());
            pstmt.setString(2,pCadastro.getTamanho());
            pstmt.setString(3,pCadastro.getCategoria());
            pstmt.setString(4,pCadastro.getDescricao());
            pstmt.setInt(5,pCadastro.getQuantidade());
            pstmt.setInt(6, Math.round(pCadastro.getValor() * 100));
            
            pstmt.execute();
            
            final ResultSet resultado = pstmt.getGeneratedKeys();
            if(resultado.next()){
                int id = resultado.getInt(1);
                pCadastro.setId(id);
            }
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }finally{
            conn = Conexao.desconectar();
        }
    }

    @Override
    public Produto buscar(String nomeBusca) {
        Connection conn = Conexao.conectar();
        String sql = "SELECT * FROM produtos WHERE nome = ?;";
        PreparedStatement pstmt;
        Produto p = null;
        
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nomeBusca);
            ResultSet resultado = pstmt.executeQuery();
            
           while(resultado.next()){
                int idProd = resultado.getInt("id");
                String nomeProd = resultado.getString("nome");
                String tamanhoProd = resultado.getString("tamanho");
                String descricaoProd = resultado.getString("descricao");
                String categoriaProd = resultado.getString("categoria");
                int qtdProd = resultado.getInt("quantidade");
                float valorProd = resultado.getFloat("valor") / 100f; // converte para ter os centavos
                int catalogoProd = resultado.getInt("fkCatalogo");
                p = new Produto(idProd,nomeProd,tamanhoProd,descricaoProd,categoriaProd,qtdProd,valorProd, catalogoProd);
           }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }finally{
            conn = Conexao.desconectar();
        }
        return p;
    }

    @Override
    public Produto buscar(int codBusca) {
        Connection conn = Conexao.conectar();
        String sql = "SELECT * FROM produtos WHERE id = ?;";
        PreparedStatement pstmt;
        Produto p = null;
        
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, codBusca);
            ResultSet resultado = pstmt.executeQuery();
            
           while(resultado.next()){
                int idProd = resultado.getInt("id");
                String nomeProd = resultado.getString("nome");
                String tamanhoProd = resultado.getString("tamanho");
                String descricaoProd = resultado.getString("descricao");
                String categoriaProd = resultado.getString("categoria");
                int qtdProd = resultado.getInt("quantidade");
                float valorProd = resultado.getFloat("valor")/100f; // converte para ter os centavos
                int catalogoProd = resultado.getInt("fkCatalogo");
                p = new Produto(idProd,nomeProd,tamanhoProd,descricaoProd,categoriaProd,qtdProd,valorProd, catalogoProd);
           }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }finally{
            conn = Conexao.desconectar();
        }
        return p;
    }
    
    @Override
    public List<Produto> buscarCatalogo(int codBusca) {
        Connection conn = Conexao.conectar();
        String sql = "SELECT * FROM produtos WHERE fkCatalogo = ?;";
        PreparedStatement pstmt;
        Produto p = null;
        List<Produto> saida = new ArrayList();
        
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, codBusca);
            ResultSet resultado = pstmt.executeQuery();
            
           while(resultado.next()){
                int idProd = resultado.getInt("id");
                String nomeProd = resultado.getString("nome");
                String tamanhoProd = resultado.getString("tamanho");
                String descricaoProd = resultado.getString("descricao");
                String categoriaProd = resultado.getString("categoria");
                int qtdProd = resultado.getInt("quantidade");
                float valorProd = resultado.getFloat("valor")/100f; // converte para ter os centavos
                int catalogoProd = resultado.getInt("fkCatalogo");
                p = new Produto(idProd,nomeProd,tamanhoProd,descricaoProd,categoriaProd,qtdProd,valorProd, catalogoProd);
                saida.add(p);
           }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }finally{
            conn = Conexao.desconectar();
        }
        return saida;
    }
    
    @Override
    public boolean apagar(Produto pBusca) {
        Connection conn = Conexao.conectar();
        String sql = "DELETE FROM produtos WHERE id = ?;";
        PreparedStatement pstmt;
        
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,pBusca.getId() );
            pstmt.execute();
            pBusca.setId(0);
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }finally{
            conn = Conexao.desconectar();
        }
    }

    @Override
    public List<Produto> buscarTodosProdutos() {
        Connection conn = Conexao.conectar();
        String sql = "SELECT * FROM produtos;";
        Statement stmt;
        
        List<Produto> listaProdutos = new ArrayList();
        
        try {
            stmt = conn.createStatement();
            ResultSet resultado = stmt.executeQuery(sql);
            
            while(resultado.next()){
                int idProd = resultado.getInt("id");
                String nomeProd = resultado.getString("nome");
                String tamanhoProd = resultado.getString("tamanho");
                String descricaoProd = resultado.getString("descricao");
                String categoriaProd = resultado.getString("categoria");
                int qtdProd = resultado.getInt("quantidade");
                float valorProd = resultado.getFloat("valor")/100f; // converte para ter os centavos
                int catalogoProd = resultado.getInt("fkCatalogo");
                Produto p = new Produto(idProd,nomeProd,tamanhoProd,descricaoProd,categoriaProd,qtdProd,valorProd, catalogoProd);
                listaProdutos.add(p);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }finally{
            conn = Conexao.desconectar();
        }
        return listaProdutos;
    }
    
    @Override
    public boolean atualizarProduto(Produto produto) {
        Connection conn = Conexao.conectar();

        String sql = "UPDATE produtos SET "
            + "nome = ?, "
            + "tamanho = ?, "
            + "descricao = ?, "
            + "categoria = ?, "
            + "quantidade = ?, "
            + "fkCatalogo = ?,"
            + "valor = ? "
            + "WHERE id = ?;";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, produto.getNome());
            pstmt.setString(2, produto.getTamanho());
            pstmt.setString(3, produto.getDescricao());
            pstmt.setString(4, produto.getCategoria());
            pstmt.setInt(5, produto.getQuantidade());
            pstmt.setInt(6,produto.getFkCatalogo());
            pstmt.setInt(7, Math.round(produto.getValor() * 100));
            pstmt.setInt(8, produto.getId());

        return pstmt.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;

        } finally {
            conn = Conexao.desconectar();
    }
}

    @Override
    public List<Produto> buscaGeral(String termoBusca) {
        Connection conn = Conexao.conectar();
        String sql = "SELECT p.* FROM produtos p\n" +
                     "LEFT JOIN catalogos c ON p.fkCatalogo = c.id\n" +
                     "WHERE p.nome LIKE ? \n" +
                     "   OR p.tamanho LIKE ? \n" +
                     "   OR p.descricao LIKE ? \n" +
                     "   OR p.categoria LIKE ? \n" +    
                     "   OR p.quantidade LIKE ? \n" +
                     "   OR p.valor LIKE ?;";
        PreparedStatement pstmt;
        List<Produto> lista = new ArrayList(); 
        
        try {
            pstmt = conn.prepareStatement(sql);
            String termoFormatado = "%" + termoBusca+"%";
            
            for(int i=1; i<=5;i++){
                pstmt.setString(i, termoFormatado);
            }
            String termoValor = "%" + termoBusca.replace(",", "").replace(".", "") + "%";
            pstmt.setString(6, termoValor);
            ResultSet resultado = pstmt.executeQuery();
            
           while(resultado.next()){
                int idProd = resultado.getInt("id");
                String nomeProd = resultado.getString("nome");
                String tamanhoProd = resultado.getString("tamanho");
                String descricaoProd = resultado.getString("descricao");
                String categoriaProd = resultado.getString("categoria");
                int qtdProd = resultado.getInt("quantidade");
                float valorProd = resultado.getInt("valor") / 100f; // converte para ter os centavos
                int catalogoProd = resultado.getInt("fkCatalogo");
                Produto p = new Produto(idProd,nomeProd,tamanhoProd,descricaoProd,categoriaProd,qtdProd,valorProd, catalogoProd);
                lista.add(p);
           }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }finally{
            conn = Conexao.desconectar();
        }
        return lista;
    }

    @Override
    public List<Produto> buscarProdutoSemCatalogo() {
        Connection conn = Conexao.conectar();
        String sql = "SELECT * FROM produtos WHERE fkCatalogo IS NULL OR fkCatalogo = 0;";
        Statement stmt;
        
        List<Produto> saida = new ArrayList();
        
        try {
            stmt = conn.createStatement();
            ResultSet resultado = stmt.executeQuery(sql);
            
            while(resultado.next()){
                int idProd = resultado.getInt("id");
                String nomeProd = resultado.getString("nome");
                String tamanhoProd = resultado.getString("tamanho");
                String descricaoProd = resultado.getString("descricao");
                String categoriaProd = resultado.getString("categoria");
                int qtdProd = resultado.getInt("quantidade");
                float valorProd = resultado.getFloat("valor")/100f; // converte para ter os centavos
                int catalogoProd = resultado.getInt("fkCatalogo");
                Produto p = new Produto(idProd,nomeProd,tamanhoProd,descricaoProd,categoriaProd,qtdProd,valorProd, catalogoProd);
                saida.add(p);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }finally{
            conn = Conexao.desconectar();
        }
        return saida;
    }
}