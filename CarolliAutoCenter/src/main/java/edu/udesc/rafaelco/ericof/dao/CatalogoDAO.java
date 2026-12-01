/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.dao;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.swing.JOptionPane;

/**
 *
 * @author ossem
 */
public class CatalogoDAO implements ICatalogoDAO {
        private static Set<String> filtro = new HashSet();
        
        @Override
        public boolean cadastrarCatalogo(Catalogo catalogo) throws CatalogoException {
        String nomePadrao = catalogo.getCatalogo().trim().toLowerCase();
        
        if(filtro.contains(nomePadrao)){
                //excecao
                throw new CatalogoException("Catalogo já cadastrado!");
        }
        else{
            Catalogo catBanco = new Catalogo(nomePadrao,catalogo.getDescricao());
            
            //parte da preparação
            Connection conn = Conexao.conectar();
            String sql = "INSERT INTO catalogos (catalogo,descricao) VALUES (?,?)";
            PreparedStatement pstmt = null;
            
            try {
                pstmt = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
                pstmt.setString(1, catBanco.getCatalogo());
                pstmt.setString(2, catBanco.getDescricao());
                pstmt.executeUpdate();
                final ResultSet resultado = pstmt.getGeneratedKeys();
                if(resultado.next()){
                    filtro.add(catBanco.getCatalogo());
                    resultado.close();
                   return true; 
                }else{
                    resultado.close();
                    return false;
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Problema ao cadastrar catalogo no banco de dados!");
                return false;
            }finally{
                try {
                       if(pstmt != null)
                           pstmt.close();
                       
                    } catch (SQLException e) {
                        JOptionPane.showMessageDialog(null, "Problema fechar conexao com banco!");
                    }
                    Conexao.desconectar();
                    }
            }
        }
        
        @Override
        public boolean excluirCatalogo(Catalogo catalogo) throws CatalogoException {
            if(catalogo != null){
                Connection conn = Conexao.conectar();
                String sql = "DELETE FROM catalogos WHERE id = ?;";
                PreparedStatement pstmt;
                try {
                    pstmt = conn.prepareStatement(sql);
                    pstmt.setInt(1,catalogo.getId() );
                    pstmt.executeUpdate();
                    return true;
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    return false;
                }finally{
                    conn = Conexao.desconectar();
                }
            }else{
                throw new CatalogoException("Catalogo não selecionado!");
            }
        }

        @Override
        public boolean editarCatalogo(Catalogo catalogoAntigo, Catalogo catalogoNovo) throws CatalogoException {
            if (catalogoAntigo == null || catalogoNovo == null || 
                catalogoAntigo.getCatalogo() == null || catalogoNovo.getCatalogo() == null ||
                catalogoAntigo.getCatalogo().isBlank() || catalogoNovo.getCatalogo().isBlank()) {
                throw new CatalogoException("Nenhum catálogo foi selecionado para editar!");
            }
            
            Connection conn = Conexao.conectar();
            String sql = "UPDATE catalogos SET "
                + "catalogo = ?,"
                + "descricao = ? "
                + "WHERE id = ?;";
            
            try {
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1,catalogoNovo.getCatalogo().trim().toLowerCase());
                pstmt.setString(2,catalogoNovo.getDescricao() );
                pstmt.setInt(3,catalogoAntigo.getId() );
                if(!catalogoNovo.getCatalogo().equalsIgnoreCase(catalogoAntigo.getCatalogo())){
                if(!filtro.contains(catalogoNovo.getCatalogo().trim().toLowerCase())){
                    filtro.remove(catalogoAntigo.getCatalogo().trim().toLowerCase());
                    filtro.add(catalogoNovo.getCatalogo().trim().toLowerCase());
                }else{
                    throw new CatalogoException("Catálogo "+ catalogoNovo.getCatalogo() + " já existe!");
                }
                
            }
                pstmt.executeUpdate();
                return true;
            } catch (SQLException ex) {
                ex.printStackTrace();
                return false;
            } finally {
                conn = Conexao.desconectar();
            }
        }

        @Override
        public Map<Integer, Catalogo> buscarTodos() {
            Map<Integer,Catalogo> saida = new HashMap();
            Connection conn = Conexao.conectar();
            String sql = "SELECT * FROM catalogos;";
            Statement stmt;
            try {
            stmt = conn.createStatement();
            ResultSet resultado = stmt.executeQuery(sql);
            
            while(resultado.next()){
                String catalogo = resultado.getString("catalogo");
                int id = resultado.getInt("id");
                String descricao = resultado.getString("descricao");
                Catalogo c = new Catalogo(id, catalogo, descricao);
                saida.put(id, c);
                filtro.add(catalogo);
                }
            }catch(SQLException ex) {
                ex.printStackTrace();
            }finally{
                conn = Conexao.desconectar();
            }
            return saida;
        }
        
        @Override
        public Set<String> listarTiposUnicos() {
           return filtro;
        }

        @Override
        public Map<Integer, Catalogo> buscarGeral(String busca) {
            
            Map<Integer,Catalogo> saida = new HashMap();
            Connection conn = Conexao.conectar();
            
            String sql = "SELECT * FROM catalogos WHERE catalogo LIKE ? OR id LIKE ?;";
            PreparedStatement pstmt;
            
            try {
                pstmt = conn.prepareStatement(sql);
                String termoFormatado = "%" + busca+"%";

                pstmt.setString(1, termoFormatado);
                pstmt.setString(2, termoFormatado);
                
                ResultSet resultado = pstmt.executeQuery();
                
                while(resultado.next()){
                    String catalogo = resultado.getString("catalogo");
                    int id = resultado.getInt("id");
                    String descricao = resultado.getString("descricao");
                    Catalogo c = new Catalogo(id, catalogo, descricao);
                    saida.put(id, c);
                }
            }catch(SQLException ex) {
                ex.printStackTrace();
            }finally{
                conn = Conexao.desconectar();
            }
            return saida;
        }
        
        @Override
        public Catalogo buscar(int id) {
            Connection conn = Conexao.conectar();
            String sql = "SELECT * FROM catalogos WHERE id = ?;";
            PreparedStatement pstmt;
            Catalogo catalogo = null;
            
            try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            ResultSet resultado = pstmt.executeQuery();
            
            while(resultado.next()){
                    String cat = resultado.getString("catalogo");
                    String descricao = resultado.getString("descricao");
                    catalogo = new Catalogo(id, cat, descricao);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }finally{
            conn = Conexao.desconectar();
        }
            return catalogo;
        }
        
}