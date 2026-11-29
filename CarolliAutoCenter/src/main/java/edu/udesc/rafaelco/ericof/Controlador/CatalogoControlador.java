/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.controlador;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import edu.udesc.rafaelco.ericof.modelo.Produto;
import edu.udesc.rafaelco.ericof.visao.AdicionarCatalogoVisao;
import edu.udesc.rafaelco.ericof.visao.CatalogoVisao;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author ossem
 */
public class CatalogoControlador{
    private CatalogoVisao visao;
    private Produto modelo;
    private final ICatalogoDAO daoCatalogo;
    private final IProdutoDAO daoProduto;
    
    public CatalogoControlador(ICatalogoDAO dao,IProdutoDAO daoProduto, CatalogoVisao visao) {
        this.daoCatalogo = dao;
        this.visao = visao;
        this.daoProduto = daoProduto;
        ativarAcoes();
        atualizaCatalogo();
    }
    
    //ações dos botoões
    private void adicionatCatalogo() throws CatalogoException{
        int linha = visao.getLinhaSelecionada();
            if (linha != -1) {
                
                Catalogo c = daoCatalogo.buscar(linha);
                modelo = daoProduto.buscar(linha);
                
                if(!c.getCatalogo().equalsIgnoreCase("")){
                    throw new CatalogoException("Catalogo não está vazio!");
                }
                
                if(modelo.getQuantidade() < 1){
                    throw new CatalogoException("Estoque 0!");
                }
                
                AdicionarCatalogoVisao visao = new AdicionarCatalogoVisao();
                AdicionarCatalogoControlador addCatalogoControlador = new AdicionarCatalogoControlador(daoProduto,modelo,visao,false);
                addCatalogoControlador.ficarVisivel();
        }
            else{
            //exceção
                throw new CatalogoException("Linha não selecionada");
            }
    }
    
    private void atualizaCatalogo(){
        //recuperar os produtos
        List<Produto> lista = daoProduto.buscarTodosProdutos();    
        
        //limpar a tabela
        visao.limparTabela();
        String catalogo = "Falta implementar";
        //reconstroir
        for(Produto p: lista){
            Object[] tabela = {
                p.getId(),
                p.getNome(),
                p.getCategoria(),
                catalogo,
                p.getValor(),
                p.getQuantidade()
            };
                visao.addLinha(tabela);
            }
        }
    
   
    private void pesquisaCatalogo() throws CatalogoException{
//         List<Produto> listaPesquisa = dao.buscaGeral(visao.getBuscar());
//         visao.limparTabela();
//         
//         if(listaPesquisa.isEmpty()){
//             //exceção
//             System.out.println("");
//             atualizaCatalogo();
//             throw new CatalogoException("Nenhum produto encontrado!");
//         }
//
//         for(Produto p: listaPesquisa){
//            Catalogo c = new Catalogo(p.getId(),p.getNome(),p.getTamanho(), p.getDescricao(), p.getCategoria(),p.getQuantidade(),p.getValor(),visao.getCatalogo());
//            String catalogo = null;
//            
//            if(!c.getCatalogo().isEmpty()){
//                catalogo = c.getCatalogo();
//            }
//                
//            Object[] tabela = {
//                c.getId(),
//                c.getNome(),
//                c.getCategoria(),
//                catalogo,
//                c.getValor(),
//                c.getQuantidade()
//            };
//            visao.addLinha(tabela);
//        }         
    }
    
    
    
    public void ativarAcoes() {
        visao.addAcaoBotaoAdicionarAoCatalogo((e) -> {
            try {
                adicionatCatalogo();
            } catch (CatalogoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
        visao.addAcaoBotaoAtualizar((e) -> {
            atualizaCatalogo();
        });
        visao.addAcaoBotaoPesquisar((e) -> {
            try {
                pesquisaCatalogo();
            } catch (CatalogoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
    }
    
    public void ficarVisivel() {
        visao.setVisible(true);
    }
    
    
     
}
