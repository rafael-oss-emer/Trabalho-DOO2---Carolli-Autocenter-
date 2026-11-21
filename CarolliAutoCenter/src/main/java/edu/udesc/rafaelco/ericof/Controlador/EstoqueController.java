/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Visao.CadastrarProdutoView;
import edu.udesc.rafaelco.ericof.Visao.EstoqueView;
import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;
import edu.udesc.rafaelco.ericof.modelo.Produto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 *
 * @author Érico
 */
public class EstoqueController extends ProdutoController {

    EstoqueView view;
  
    public EstoqueController(IProdutoDAO dao, EstoqueView view) {
        super(dao);
        this.view=view;
        
        ativarAcoes();
        view.popularCategoria();
        view.popularOrdenacao();
    }
 
    @Override
    public void ativarAcoes() {
        view.botaoAdcionarProduto(e->acaoAdicionarProduto());
        view.botaoAlterar(e -> acaoAlterar());
        view.botaoAtualizarTabela(e->acaoAtualizarTabela());
        view.botaoExcluir(e->acaoExcluir());
        view.botaoPesquisar(e->acaoPesquisar());
    }


    private void acaoAdicionarProduto() {
        //criar tela de cadastro
        CadastrarProdutoView fromulario = new CadastrarProdutoView();
        
        CadastrarProdutoController controller = new CadastrarProdutoController(dao, fromulario);
        
        controller.ficarVisivel();
        
        
    }

    private void acaoAlterar() {
        //criar tela de cadastro, preenchido para atualizar produto
        
          int id = view.getIdSelecionado();
          
            if (id == -1) {
                view.mostrarMensagem("Selecione um produto para alterar.");
                return;
            }
            
        Produto produto = dao.buscar(id);
        
            if (produto == null) {
                view.mostrarMensagem("Produto não encontrado.");
                return;
            }

        
        CadastrarProdutoView formulario = new CadastrarProdutoView();
        
        
        CadastrarProdutoController controller  = new CadastrarProdutoController(dao, formulario, produto);
        
        controller.ficarVisivel();
    }

    private void acaoAtualizarTabela() {
        //atulizar a tabela com base nos fatores selecionados, filtro ou ordem
        
        ArrayList<Produto> produtos = new ArrayList(dao.buscarTodosProdutos());
        
        produtos.add(new Produto(
             1, "Pneu Michelin", "R15", "Pneu para carro",
            "Pneus", 10, 350.00f
            ));
            
        produtos.add(new Produto(
            2, "Câmara de Ar", "R14", "Câmara para pneu",
            "Câmaras de Ar", 5, 45.00f
            ));
        
        filtrarProdutos(produtos);
        ordenarProdutos(produtos);
        
        view.limparTabela();
        
        for(Produto p: produtos){
            
            Object[] linha={
                p.getId(),
                p.getNome(),
                p.getCategoria(),
                p.getTamanho(),
                p.getValor(),
                p.getQuantidade()
            };
            
            view.addLinha(linha);
        }
        
        
        }

    private void filtrarProdutos(ArrayList<Produto> produtos) {
        
        String categoria = view.getCategoria();
        
        if(categoria==null||categoria.equals("Todas"))
            return;
        
        produtos.removeIf(produto -> !categoria.equalsIgnoreCase(produto.getCategoria()));
       
    }
    
    private void ordenarProdutos(ArrayList<Produto> produtos) {
        
        switch (view.getFiltro()) {
            case 0:
                produtos.sort(Comparator.comparingInt(Produto::getId));
                break;
            
            case 1:
                Collections.sort(produtos);
                break;
                
            case 2:
                produtos.sort(Comparator.comparingDouble(Produto::getValor).reversed());
                break;
            
            case 3:
                produtos.sort(Comparator.comparingDouble(Produto::getValor));
                break;
        
            case 4:
                produtos.sort(Comparator.comparingInt(Produto::getQuantidade));
                break;
        }
        
    }

    private void acaoExcluir() {
        //exclur item
        
        int id = view.getIdSelecionado();
        Produto p = dao.buscar(id);
        
        dao.apagar(p);
    }

    private void acaoPesquisar() {
        //pesquisar no banco.
        
        Produto p = dao.buscar(view.getNomeProduto());
        
        view.limparTabela();
        
        if (p == null) {
            view.mostrarMensagem("Produto não encontrado!");
            return;
        }
        
        Object[] linha = {
                p.getId(),
                p.getNome(),
                p.getCategoria(),
                p.getTamanho(),
                p.getValor(),
                p.getQuantidade()
        };
        
        view.addLinha(linha);
                
        
        
    }
    
    @Override
    public void ficarVisivel() {
        view.setVisible(true);
    }

}
