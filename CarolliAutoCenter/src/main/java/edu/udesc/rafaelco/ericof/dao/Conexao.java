/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.dao;

/**
 *
 * @author ossem
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
    private static Connection conn = null;
    private static final String URL = "jdbc:sqlite:banco.db";
    
    
    public static Connection conectar(){
        try{
            return conn = DriverManager.getConnection(URL);
        }
        catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
 
    public static Connection desconectar(){
        if(conn != null){
            try {
                conn.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
        return null;
    }
    
    private static void criarTabelaProduto() {
        Connection conn = Conexao.conectar();
        String sql= "CREATE TABLE IF NOT EXISTS produtos("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nome VARCHAR(100),"
                + "tamanho VARCHAR(15), "
                + "descricao VARCHAR(200),"
                + "categoria VARCHAR(10),"
                + "quantidade INT,"
                + "valor INT,"
                + "fkCatalogo INT,"
                + "FOREIGN KEY(fkCatalogo) REFERENCES catalogos(id)" //precisa sempre dividir por 100 e multiplicar por 100 quando mexer com valor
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
    
    private static void criarTabelaCatalogo(){
        Connection conn = Conexao.conectar();
        String sql= "CREATE TABLE IF NOT EXISTS catalogos("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "catalogo VARCHAR(10),"
                + "descricao VARCHAR(200)"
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
    
    public static void criarBanco(){
        criarTabelaCatalogo();
        criarTabelaProduto();
    }
 }