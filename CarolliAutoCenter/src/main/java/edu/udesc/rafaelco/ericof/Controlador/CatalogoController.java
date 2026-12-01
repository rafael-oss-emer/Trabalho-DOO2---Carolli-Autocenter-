/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Visao.CatalogosView;
import edu.udesc.rafaelco.ericof.Visao.GerenciarCatalogoView;
import edu.udesc.rafaelco.ericof.Visao.ManterCatalogoView;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import java.util.Map;

/**
 *
 * @author ossem
 */
public class CatalogoController {
    private CatalogosView visao;
    private Catalogo modelo;
    private ICatalogoDAO dao;

    public CatalogoController(CatalogosView visao, ICatalogoDAO dao) {
        this.visao = visao;
        this.dao = dao;
        ativarAcoes();
        atualizarCatalogo();
    }

    public CatalogoController(CatalogosView visao, Catalogo modelo, ICatalogoDAO dao) {
        this.visao = visao;
        this.modelo = modelo;
        this.dao = dao;
        ativarAcoes();
        atualizarCatalogo();
    }
   
    
    private void atualizarCatalogo(){
        //recuperar os catalogo
        Map<Integer,Catalogo> lista = dao.buscarTodos();    
        
        //limpar a tabela
        visao.limparTabela();
        
        //reconstroir
        lista.forEach((id,modelo)->{
            Object[] tabela = {
                modelo.getId(),
                modelo.getCatalogo()
            };
            visao.addLinha(tabela);
        });
    }
    
    private void gerenciarCatalogo(){
        int linha = visao.getLinhaSelecionada();
        GerenciarCatalogoView gerenciarVisao = new GerenciarCatalogoView();
        if( linha > 0){
            modelo = dao.buscar(linha);
            //instancia a visao e o controlador
            GerenciarCatalogoController gerenciarControlador = new GerenciarCatalogoController(modelo, dao, gerenciarVisao);
            gerenciarControlador.ficarVisivel();
        }else{
           //exceção
        }
    }
    
    public void ficarVisivel(){
        visao.setVisible(true);
    }
    
    private void ativarAcoes(){
        atualizarCatalogo();
        visao.addAcaoGerenciarCatalogo((e) -> {
            gerenciarCatalogo();
        });
    }
    
}
