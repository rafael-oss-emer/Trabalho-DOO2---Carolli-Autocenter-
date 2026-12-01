/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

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
        ativarAcoes();
    }
    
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
    
    private void buscarProdutosCatalogo() {
        Catalogo idCatalogoSelecionado = visao.getCatalogoSelecionado();
        
        List<Produto> lista;
        
        switch(idCatalogoSelecionado.getId()){
            case -1:
                //exceção
                break;
            case 0:
                lista = dao.buscarTodosProdutos();
    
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

    private void adicionarAoCatalogo() {
    int id = visao.getLinhaSelecionada();
    Catalogo catalogoSelecionado = visao.getCatalogoSelecionado();

    if (id != -1 && catalogoSelecionado != null) {
        Produto p = dao.buscar(id);
        if (p != null) {
            p.setFkCatalogo(catalogoSelecionado.getId());
            if (dao.atualizarProduto(p)) {
                JOptionPane.showMessageDialog(null, "Produto adicionado ao catalogo com sucesso!");
                atualizarCatalogo();
            }
        }
    } else {
        JOptionPane.showMessageDialog(null, "Selecione um produto e um catálogo válidos!");
    }
}

    
    private void atualizarCatalogo(){
        //recuperar os produtos relacionados ao catalogo
        List<Produto> lista = dao.buscarTodosProdutos();
        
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
    
    private void ativarAcoes(){
        visao.addAcaoBuscar((e) -> {
            buscarProdutosCatalogo();
        });
        visao.addAcaoAdicionarAoCatalogo((e) -> {
            adicionarAoCatalogo();
        });
    }
    
    public void ficarVisivel() {
        visao.setVisible(true);
    }
    
}
