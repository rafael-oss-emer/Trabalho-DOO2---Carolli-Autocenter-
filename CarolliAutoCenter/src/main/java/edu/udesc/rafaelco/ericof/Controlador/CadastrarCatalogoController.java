/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.Visao.CadastrarCatalogoView;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import javax.swing.JOptionPane;

/**
 *
 * @author ossem
 */
public class CadastrarCatalogoController {
    private CadastrarCatalogoView visao;
    private ICatalogoDAO dao;
    private Catalogo modelo;
    private boolean ehEditar;

    public CadastrarCatalogoController(CadastrarCatalogoView visao, ICatalogoDAO dao,boolean ehEditar) {
        this.visao = visao;
        this.dao = dao;
        this.ehEditar = ehEditar;
        dadosEdicao();
        ativarAcoes();
    }
    
    public CadastrarCatalogoController(CadastrarCatalogoView visao, Catalogo modelo, ICatalogoDAO dao, boolean ehEditar) {
        this.visao = visao;
        this.dao = dao;
        this.modelo = modelo;
        this.ehEditar = ehEditar;
        
        dadosEdicao();
        ativarAcoes();
    }
    
    private void cadastrarCatalogo(){
        //recuperar os dados do novo catalogo(e das edições do catalogo)
        String catalogoRec = visao.getCatalogo();
        String descricaoRec = visao.getDescricao();
        
        //validar
        modelo = new Catalogo(catalogoRec, descricaoRec);
            
        try{
            modelo.validar();
            
            // mandar pro banco
            dao.cadastrarCatalogo(modelo);
            
        }catch(CatalogoException ex){
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
    
    private void dadosEdicao(){
        if(this.ehEditar){
            visao.setCatalogo(modelo.getCatalogo());
            visao.setDescricao(modelo.getDescricao());
        }
    }
    
    private void editarCatalogo(){
    String catalogoRec = visao.getCatalogo();
    String descricaoRec = visao.getDescricao();
    
    Catalogo catalogoNovo = new Catalogo(catalogoRec, descricaoRec);
    
    try {
        catalogoNovo.validar();
        
        dao.editarCatalogo(this.modelo, catalogoNovo);
        
        this.modelo = catalogoNovo; 
        JOptionPane.showMessageDialog(null, "Catalogo editado com sucesso!");
        visao.limparCampos();
        visao.setVisible(false);
        
    } catch (CatalogoException ex) {
        JOptionPane.showMessageDialog(null, ex.getMessage());
    }
}
   
    private void cancelarCadastro(){
        visao.limparCampos();
        visao.setVisible(false);
    }
    
    private void ativarAcoes(){
        visao.addAcaoCadastrarCatalogo((e) -> {
            if(ehEditar){
               editarCatalogo();
            }else{
               cadastrarCatalogo();
            }
        });
        visao.addCancelar((e) -> {
            cancelarCadastro();
        });
    }
    
    public void ficarVisivel(){
        visao.setVisible(true);
    }
}
