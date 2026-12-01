/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.Visao.GerenciarCatalogoView;
import edu.udesc.rafaelco.ericof.dao.ProdutoDAO;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import edu.udesc.rafaelco.ericof.modelo.Produto;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.swing.JOptionPane;

/**
 *
 * @author ossem
 */
public class GerenciarCatalogoController {
    private Catalogo modelo;
    private GerenciarCatalogoView visao;
    private IProdutoDAO dao;
    private ICatalogoDAO daoCatalogo;

    public GerenciarCatalogoController(Catalogo modelo,ICatalogoDAO dao, GerenciarCatalogoView visao) {
        this.modelo = modelo;
        this.visao = visao;
        this.daoCatalogo = dao;
        this.dao = new ProdutoDAO();
        atualizarComboboxCatalogo();
        atualizarCatalogo();
        ativarAcoes();
    }
    
    //principais
    private void adicionarAoCatalogo() throws CatalogoException{
    int id = visao.getLinhaSelecionada();
    Catalogo catalogoSelecionado = visao.getCatalogoSelecionado();

    if (id != -1 && catalogoSelecionado != null) {
        Produto p = dao.buscar(id);
        if (p != null) {
            p.setFkCatalogo(catalogoSelecionado.getId());
            if (dao.atualizarProduto(p)) {
                throw new CatalogoException("Produto adicionado ao catalogo com sucesso!");
            }
            atualizarCatalogo();
        }
        else{
            throw new CatalogoException("Produto não encontrado!");
        }
    } 
    else {
        throw  new CatalogoException("Selecione um produto e um catálogo válidos!");
    }
    
    }
    
    private void removerDoCatalogo()throws CatalogoException{
        int id = visao.getLinhaSelecionada();

    if (id != -1) {
        Produto p = dao.buscar(id);
        if (p != null) {
            p.setFkCatalogo(0);
            if (dao.atualizarProduto(p)){
                throw new CatalogoException("Produto removido do catalogo com sucesso!");
            }
            atualizarCatalogo();
        }
    } else {
        throw new CatalogoException("Selecione um produto válido!");
    }
    }
    
    private void cancelar(){
        visao.setVisible(false);
    }
    
    //auxiliares
    private void atualizarComboboxCatalogo(){
        //recuperar os catalogo
        List<Produto> lista;
        Catalogo catalogoSelecionado = visao.getCatalogoSelecionado();
        
        if(catalogoSelecionado == null){
            //populando combobox
            Catalogo todos = new Catalogo(0,"Todos","Retorna todos os produtos");
            visao.popularCombobox(todos);
            visao.popularCombobox(modelo);
        }else
            if(catalogoSelecionado.getId() == 0){
                lista = dao.buscarTodosProdutos();
                //limpar a tabela
                visao.limparTabela();
        
                //reconstroir
                lista.forEach((modelo)->{
                    Object[] tabela = {
                        modelo.getId(),
                        modelo.getNome(),
                        modelo.getCategoria(),
                        modelo.getTamanho(),
                        modelo.getValor()
                    };
                    visao.addLinha(tabela);
                });
            }
            else{
                lista = dao.buscaGeral(""+visao.getCatalogoSelecionado());
        
                //limpar a tabela
                visao.limparTabela();
        
                //reconstroir
                lista.forEach((modelo)->{
                    Object[] tabela = {
                        modelo.getId(),
                        modelo.getNome(),
                        modelo.getCategoria(),
                        modelo.getTamanho(),
                        modelo.getValor()
                    };
                    visao.addLinha(tabela);
                });
            }       
    }
    
    private void buscarProdutosCatalogo()throws CatalogoException{
        Catalogo idCatalogoSelecionado = visao.getCatalogoSelecionado();
        List<Produto> lista;
        
        switch(idCatalogoSelecionado.getId()){
            case -1:
                //funciona como break
                throw new CatalogoException("Selecione um catalogo para gerenciar!");
            case 0:
                //tem que ser um buscar que mostre apenas 
                //os produtos daquele catalogo
                lista = dao.buscarProdutoSemCatalogo();
    
                visao.limparTabela();
    
                lista.forEach((modelo) -> {
                    Object[] tabela = {
                    modelo.getId(),
                    modelo.getNome(),
                    modelo.getCategoria(),
                    modelo.getTamanho(),
                    modelo.getValor()
                };
                visao.addLinha(tabela);
                });
                
                break;
            default:
                lista = dao.buscarCatalogo(idCatalogoSelecionado.getId());
    
                visao.limparTabela();
    
                lista.forEach((modelo) -> {
                    Object[] tabela = {
                    modelo.getId(),
                    modelo.getNome(),
                    modelo.getCategoria(),
                    modelo.getTamanho(),
                    modelo.getValor()
                };
                visao.addLinha(tabela);
                });
            break;
        }
    }
    
    private void atualizarCatalogo(){
        //recuperar os produtos relacionados ao catalogo
        List<Produto> lista = dao.buscarProdutoSemCatalogo();
        
        //limpar a tabela
        visao.limparTabela();
        
        //reconstroir
        lista.forEach((modelo)->{
            Object[] tabela = {
                modelo.getId(),
                modelo.getNome(),
                modelo.getCategoria(),
                modelo.getTamanho(),
                modelo.getValor()
            };
            visao.addLinha(tabela);
        });
    }
    
    //padroes
    private void ativarAcoes(){
        visao.addAcaoBuscar((e) -> {
            try {
                buscarProdutosCatalogo();
            } catch (CatalogoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
        visao.addAcaoAdicionarAoCatalogo((e) -> {
            try {
                adicionarAoCatalogo();
            } catch (CatalogoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
        visao.addRemoverDoCatalogo((e) -> {
            try {
                removerDoCatalogo();
            } catch (CatalogoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
        visao.addCancelar((e) -> {
            cancelar();
        });
    }
    
    public void ficarVisivel() {
        visao.setVisible(true);
    }
    
}
