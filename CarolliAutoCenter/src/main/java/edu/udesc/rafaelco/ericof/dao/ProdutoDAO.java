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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produto buscar(String nome) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produto buscar(int larguraBanda, int alturaLateral, char construcao, int diametroInterno) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produto buscar(int codigo) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produto buscar(float valorMin, float ValorMax) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean apagar(Produto p) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
                int id = resultado.getInt("id");
                String nome = resultado.getString("nome");
                String tamanho = resultado.getString("tamanho");
                float valor = resultado.getInt("valor")/100; // converte para ter os centavos
                Produto p = new Produto(id,nome,tamanho,valor);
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
