/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Visao.CadastrarProdutoView;
import edu.udesc.rafaelco.ericof.Visao.EstoqueView;
import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;
import edu.udesc.rafaelco.ericof.modelo.Produto;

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
        //atuliazr a tabela com base nos fatores selecionados, seja nome filtro ou ordem
        //usar sitch case
        
  
        
        }

    private void acaoExcluir() {
        //exclur item
        
        int id = view.getIdSelecionado();
        Produto p = dao.buscar(id);
        
        dao.apagar(p);
    }

    private void acaoPesquisar() {
        //pesquisar no banco.
    }
    
    @Override
    public void ficarVisivel() {
        view.setVisible(true);
    }
}
