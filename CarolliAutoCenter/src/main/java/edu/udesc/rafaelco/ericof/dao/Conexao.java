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
 }