/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.Visao.CatalogosView;
import edu.udesc.rafaelco.ericof.Visao.GerenciarCatalogoView;
import edu.udesc.rafaelco.ericof.Visao.ManterCatalogoView;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import java.util.Map;
import javax.swing.JOptionPane;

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
    
    private void gerenciarCatalogo() throws CatalogoException{
        int linha = visao.getLinhaSelecionada();
        GerenciarCatalogoView gerenciarVisao = new GerenciarCatalogoView();
        if( linha > 0){
            modelo = dao.buscar(linha);
            //instancia a visao e o controlador
            GerenciarCatalogoController gerenciarControlador = new GerenciarCatalogoController(modelo, dao, gerenciarVisao);
            gerenciarControlador.ficarVisivel();
        }else{
           //exceção
           throw new CatalogoException("Selecione um catalogo para gerenciar!");
        }
    }
    
    private void pesquisa()throws CatalogoException{
        //resgata o que foi inserido no campo
        String pesquisa = visao.getPesquisa();
        //procura no banco
        Map<Integer,Catalogo> catalogosAchados = dao.buscarGeral(pesquisa);
        //retorna se encontrar
        if(catalogosAchados.isEmpty()){
            //exceção
            throw new CatalogoException("Nenhum catalogo encontrado ou relacionado ao termo de busca!");
        }
        //limpar a tabela
        visao.limparTabela();
        
        //reconstroir
        catalogosAchados.forEach((id,modelo)->{
            Object[] tabela = {
                modelo.getId(),
                modelo.getCatalogo()
            };
            visao.addLinha(tabela);
        });
    }
    
    private void cancelar(){
        visao.setVisible(false);
    }
    
    public void ficarVisivel(){
        visao.setVisible(true);
    }
    
    private void ativarAcoes(){
        atualizarCatalogo();
        visao.addAcaoGerenciarCatalogo((e) -> {
            try {
                gerenciarCatalogo();
            } catch (CatalogoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
        visao.addAcaoCancelar((e) -> {
            cancelar();
        });
        visao.addAcaoPesquisa((e) -> {
            try {
                pesquisa();
            } catch (CatalogoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
        
    }
    
}
