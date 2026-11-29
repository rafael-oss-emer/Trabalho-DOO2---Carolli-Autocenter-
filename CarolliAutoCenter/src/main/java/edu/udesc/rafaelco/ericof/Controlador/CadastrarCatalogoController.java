/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.Visao.CriarCatalogoVisao;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import javax.swing.JOptionPane;

/**
 *
 * @author ossem
 */
public class CadastrarCatalogoController {
    private CriarCatalogoVisao visao;
    private ICatalogoDAO dao;
    private Catalogo modelo;

    public CadastrarCatalogoController(CriarCatalogoVisao visao, ICatalogoDAO dao) {
        this.visao = visao;
        this.dao = dao;
        ativarAcoes();
    }
    
    private void cadastrarCatalogo(){
        //recuperar os dados 
        String catalogoRec = visao.getCatalogo();
        String descricaoRec = visao.getDescricao();
        
        //validar
        modelo = new Catalogo(catalogoRec, descricaoRec);
        System.out.println(modelo.getId());
        try{
            modelo.validar();
            
            // mandar pro banco
            dao.cadastrarCatalogo(modelo);
            JOptionPane.showMessageDialog(null, "Catalogo cadastrado com sucesso!");
            visao.limparCampos();
        }catch(CatalogoException ex){
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
    
    private void cancelarCadastro(){
        visao.limparCampos();
        visao.setVisible(false);
    }
    
    private void ativarAcoes(){
        visao.addAcaoCadastrarCatalogo((e) -> {
            cadastrarCatalogo();
        });
        visao.addCancelar((e) -> {
            cancelarCadastro();
        });
    }
    
    public void ficarVisivel(){
        visao.setVisible(true);
    }
}
