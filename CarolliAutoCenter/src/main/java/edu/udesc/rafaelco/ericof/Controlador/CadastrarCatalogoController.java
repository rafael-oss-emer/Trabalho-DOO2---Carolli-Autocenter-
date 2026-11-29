/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.Visao.CriarCatalogoView;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import javax.swing.JOptionPane;

/**
 *
 * @author ossem
 */
public class CadastrarCatalogoController {
    private CriarCatalogoView visao;
    private ICatalogoDAO dao;
    private Catalogo modelo;
    private boolean ehEditar;

    public CadastrarCatalogoController(CriarCatalogoView visao, ICatalogoDAO dao,boolean ehEditar) {
        this.visao = visao;
        this.dao = dao;
        this.ehEditar = ehEditar;
        ativarAcoes();
    }
    
    public CadastrarCatalogoController(CriarCatalogoView visao, Catalogo modelo, ICatalogoDAO dao, boolean ehEditar) {
        this.visao = visao;
        this.dao = dao;
        this.modelo = modelo;
        this.ehEditar = ehEditar;
        
        if(ehEditar){
            visao.setCatalogo(modelo.getCatalogo());
            visao.setDescricao(modelo.getDescricao());
        }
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
            JOptionPane.showMessageDialog(null, "Catalogo cadastrado com sucesso!");
            visao.limparCampos();
            visao.setVisible(false);
        }catch(CatalogoException ex){
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
    
    private void editarCatalogo() {
    String catalogoRec = visao.getCatalogo();
    String descricaoRec = visao.getDescricao();
    
    // Cria um objeto temporário para não estragar o "modelo" original caso dê erro
    Catalogo catalogoNovo = new Catalogo(catalogoRec, descricaoRec);
    
    try {
        catalogoNovo.validar();
        
        // Passa o "modelo" (que ainda é o antigo) e o "catalogoNovo"
        dao.editarCatalogo(this.modelo, catalogoNovo);
        
        // Só atualiza o atributo da classe DEPOIS que deu tudo certo
        this.modelo = catalogoNovo; 
        
        
        JOptionPane.showMessageDialog(null, "Catalogo editado com sucesso!");
        visao.limparCampos();
        visao.setVisible(false); // Recomendado fechar a tela após editar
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
