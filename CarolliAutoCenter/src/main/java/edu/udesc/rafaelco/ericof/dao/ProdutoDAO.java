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
    
    private List<Produto> listaProdutos = new ArrayList();
    
    private void criarTabela(){
        Connection conn = Conexao.conectar();
        String sql= "CREATE TABLE IF NOT EXISTS produtos("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nome VARCHAR(100),"
                + "tamanho VARCHAR(15), "
                + "valor INTEGER" //precisa sempre dividir por 100 e multiplicar por 100 quando mexer com valor
                + ");";

        Statement stmt = null;
        try{
            stmt = conn.createStatement();
            stmt.execute(sql);
        }catch(Exception ex){
            ex.printStackTrace();  
        }finally{
            conn = Conexao.desconectar();
        }
    }
    
    public ProdutoDAO(){
        criarTabela();
    }
    
    @Override
    public boolean cadastrarProduto(Produto p) {
        Connection conn = Conexao.conectar();
        
        String sql = "INSERT INTO produtos (nome,tamanho,valor) VALUES(?, ?, ?);";
        PreparedStatement pstmt;
        
        try {
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1,p.getNome());
            pstmt.setString(2,p.getTamanho());
            pstmt.setFloat(3,p.getValor());
            
            pstmt.execute();
            
            final ResultSet resultado = pstmt.getGeneratedKeys();
            if(resultado.next()){
                int id = resultado.getInt(1);
                p.setId(id);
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
    public Produto buscar(String NOME) {
        Connection conn = Conexao.conectar();
        String sql = "SELECT * FROM produtos WHERE nome = ?;";
        PreparedStatement pstmt;
        Produto p = null;
        
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, NOME);
            ResultSet resultado = pstmt.executeQuery();
            
           while(resultado.next()){
                int idProd = resultado.getInt("id");
                String nomeProd = resultado.getString("nome");
                String tamanhoProd = resultado.getString("tamanho");
                float valorProd = resultado.getInt("valor")/100f; // converte para ter os centavos
                p = new Produto(idProd,nomeProd,tamanhoProd,
                    "" /* descricao temporaria */,
                    "" /* categoria temporaria */,
                    0 /* quantidade temporaria */,
                    valorProd);
           }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }finally{
            conn = Conexao.desconectar();
        }
        return p;
    }

    @Override
    public Produto buscar(int codigo) {
        Connection conn = Conexao.conectar();
        String sql = "SELECT * FROM produtos WHERE id = ?;";
        PreparedStatement pstmt;
        Produto p = null;
        
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, codigo);
            ResultSet resultado = pstmt.executeQuery();
            
           while(resultado.next()){
                int idProd = resultado.getInt("id");
                String nomeProd = resultado.getString("nome");
                String tamanhoProd = resultado.getString("tamanho");
                float valorProd = resultado.getInt("valor")/100f; // converte para ter os centavos
                p = new Produto(idProd,nomeProd,tamanhoProd,
                    "" /* descricao temporaria */,
                    "" /* categoria temporaria */,
                    0 /* quantidade temporaria */,
                    valorProd);
           }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }finally{
            conn = Conexao.desconectar();
        }
        return p;
    }

    @Override
    public Produto buscar(float valorMin, float valorMax) {
        Connection conn = Conexao.conectar();
        String sql = "SELECT * FROM produtos WHERE valor >= ? AND valor <= ?;";
        PreparedStatement pstmt;
        Produto p = null;
        
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, ""+valorMin);
            pstmt.setString(2, ""+valorMax);
            ResultSet resultado = pstmt.executeQuery();
            
           while(resultado.next()){
                int idProd = resultado.getInt("id");
                String nomeProd = resultado.getString("nome");
                String tamanhoProd = resultado.getString("tamanho");
                float valorProd = resultado.getInt("valor")/100f; // converte para ter os centavos
                p = new Produto(idProd,nomeProd,tamanhoProd,
                    "" /* descricao temporaria */,
                    "" /* categoria temporaria */,
                    0 /* quantidade temporaria */
                    ,valorProd);
           }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }finally{
            conn = Conexao.desconectar();
        }
        return p;
    }

    @Override
    public boolean apagar(Produto p) {
        Connection conn = Conexao.conectar();
        String sql = "DELETE FROM produtos WHERE id = ?;";
        PreparedStatement pstmt;
        
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, String.valueOf(p.getId()));
            pstmt.execute();
            p.setId(0);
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
        
        try {
            stmt = conn.createStatement();
            ResultSet resultado = stmt.executeQuery(sql);
            
            while(resultado.next()){
                int idProd = resultado.getInt("id");
                String nomeProd = resultado.getString("nome");
                String tamanhoProd = resultado.getString("tamanho");
                float valorProd = resultado.getInt("valor")/100f; // converte para ter os centavos
                Produto p = new Produto(idProd,nomeProd,tamanhoProd,
                    "" /* descricao temporaria */,
                    "" /* categoria temporaria */,
                    0 /* quantidade temporaria */,
                    valorProd);
                this.listaProdutos.add(p);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }finally{
            conn = Conexao.desconectar();
        }
        return this.listaProdutos;
    }
    
}
