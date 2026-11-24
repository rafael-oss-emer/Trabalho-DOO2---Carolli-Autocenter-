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
//        int linha = visao.getLinhaSelecionada();
//            if (linha != -1) {
//                Catalogo produtoSelecionado = visao.getProdutoParaAdicionar();
//                int estoque = produtoSelecionado.getQuantidade();
//                
//                if(!produtoSelecionado.getCatalogo().equalsIgnoreCase("")){
//                //exceção
//                    System.out.println("catalogo vazio");
//            }
//                if(estoque < 1){
//                //exceção
//                    System.out.println("Estoque 0");
//            }
//                System.out.println("Botão clicado");
//                AdicionarCatalogoVisao visao = new AdicionarCatalogoVisao();
//                AdicionarCatalogoControlador addCatalogoControlador = new AdicionarCatalogoControlador(dao,produtoSelecionado,visao);
//                System.out.println("Criado as instancias de tela e controlador de adicionar e deixando ");
//                addCatalogoControlador.ficarVisivel();
//        }else{
//            //exceção
//                System.out.println("linha não selecionada");
//        }

        
    }
    
    private void atualizaCatalogo(){
        List<Produto> lista = dao.buscarTodosProdutos();
        visao.limparTabela();
        for(Produto p: lista){
            Object[] tabela = {
                p.getId(),
                p.getNome(),
                p.getQuantidade(),
                p.getDescricao(),
                p.getTamanho(),
                p.getValor()
            };
            visao.addLinha(tabela);
        }
    }
   
    private void pesquisaCatalogo(String busca){
        List<Produto> lista = dao.buscaGeral(busca);
        //tem que exibir na tabela daí
        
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
        });
    }

    @Override
    public void ficarVisivel() {
        visao.setVisible(true);
    }
    
    
     
}
