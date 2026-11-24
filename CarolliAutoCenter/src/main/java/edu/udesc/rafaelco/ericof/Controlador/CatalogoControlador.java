/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.controlador;

import edu.udesc.rafaelco.ericof.Controlador.ProdutoController;
import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import edu.udesc.rafaelco.ericof.modelo.Produto;
import edu.udesc.rafaelco.ericof.visao.AdicionarCatalogoVisao;
import edu.udesc.rafaelco.ericof.visao.CatalogoVisao;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author ossem
 */
public class CatalogoControlador extends ProdutoController{
    private CatalogoVisao visao;
    private Produto modelo;
    
    public CatalogoControlador(IProdutoDAO dao, CatalogoVisao visao) {
        super(dao);
        this.visao = visao;
        ativarAcoes();
        
    }
    
    private void adicionatCatalogo(){
        int linha = visao.getLinhaSelecionada();
            if (linha != -1) {
                Produto produtoSelecionado = dao.buscar(visao.getLinhaSelecionada());
                Catalogo produtoCatalogo = new Catalogo(produtoSelecionado.getNome(),produtoSelecionado.getTamanho(), produtoSelecionado.getDescricao(), produtoSelecionado.getCategoria(),produtoSelecionado.getQuantidade(),produtoSelecionado.getValor(),visao.getCatalogo());
                int estoque = produtoCatalogo.getQuantidade();
                
                if(!produtoCatalogo.getCatalogo().equalsIgnoreCase("")){
                //exceção
                    System.out.println("catalogo vazio");
            }
                if(estoque < 1){
                //exceção
                    System.out.println("Estoque 0");
            }
                System.out.println("Botão clicado");
                AdicionarCatalogoVisao visao = new AdicionarCatalogoVisao();
                AdicionarCatalogoControlador addCatalogoControlador = new AdicionarCatalogoControlador(dao,produtoCatalogo,visao);
                System.out.println("Criado as instancias de tela e controlador de adicionar e deixando ");
                addCatalogoControlador.ficarVisivel();
        }else{
            //exceção
                System.out.println("linha não selecionada");
        }

        
    }
    
    private void atualizaCatalogo(){
        List<Produto> lista = dao.buscarTodosProdutos();
        visao.limparTabela();
        visao.limparCampos();
                
        for(Produto p: lista){
            Catalogo c = new Catalogo(p.getId(),p.getNome(),p.getTamanho(), p.getDescricao(), p.getCategoria(),p.getQuantidade(),p.getValor(),visao.getCatalogo());
            String catalogo = null;
            
            if(!c.getCatalogo().isEmpty()){
                catalogo = c.getCatalogo();
            }
                
            Object[] tabela = {
                c.getId(),
                c.getNome(),
                c.getCategoria(),
                catalogo,
                c.getValor(),
                c.getQuantidade()
            };
            visao.addLinha(tabela);
        }
    }
   
    private void pesquisaCatalogo(){
         List<Produto> listaPesquisa = dao.buscaGeral(visao.getBuscar());
         visao.limparTabela();
         
         if(listaPesquisa.isEmpty()){
             //exceção
             System.out.println("Nenhum produto encontrado!");
             atualizaCatalogo();
             return;
         }

         for(Produto p: listaPesquisa){
            Catalogo c = new Catalogo(p.getId(),p.getNome(),p.getTamanho(), p.getDescricao(), p.getCategoria(),p.getQuantidade(),p.getValor(),visao.getCatalogo());
            String catalogo = null;
            
            if(!c.getCatalogo().isEmpty()){
                catalogo = c.getCatalogo();
            }
                
            Object[] tabela = {
                c.getId(),
                c.getNome(),
                c.getCategoria(),
                catalogo,
                c.getValor(),
                c.getQuantidade()
            };
            visao.addLinha(tabela);
        }
         
    }
    
    
    
    @Override
    public void ativarAcoes() {
        visao.addAcaoBotaoAdicionarAoCatalogo((e) -> {
            adicionatCatalogo();
        });
        visao.addAcaoBotaoAtualizar((e) -> {
            atualizaCatalogo();
        });
        visao.addAcaoBotaoPesquisar((e) -> {
            pesquisaCatalogo();
        });
    }

    @Override
    public void ficarVisivel() {
        visao.setVisible(true);
    }
    
    
     
}
