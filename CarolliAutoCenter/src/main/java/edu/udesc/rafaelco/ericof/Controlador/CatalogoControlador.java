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
        //seleciona a linha
        int linha = visao.getLinhaSelecionada();
        //verifica se selecionou a linha
            if (linha != -1) {
                modelo = daoProduto.buscar(linha);
                
                //vai ter mais uma exceção pois precisa verificar se já está em um catalogo, se sim perguntar se quer editar
                
                if(modelo == null){
                    //exceção, produto não encontrado
                    throw new CatalogoException("Produto não encontrado!");
                }  
                //instancia e exibe a tela
                AdicionarCatalogoVisao visao = new AdicionarCatalogoVisao();
                //as informações do produto que será atrelado ao catalogo vai estar no modelo, o daoCatalogo passa pois vai criar uma instancia na tabela e atrelará elas
                AdicionarCatalogoControlador addCatalogoControlador = new AdicionarCatalogoControlador(daoCatalogo,modelo,visao,false);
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
        visao.addAcaoAdicionarCatalogo((e) -> {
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
