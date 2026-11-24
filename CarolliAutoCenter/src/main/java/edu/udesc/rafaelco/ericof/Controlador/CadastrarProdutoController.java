/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Excecao.ProdutoException;
import edu.udesc.rafaelco.ericof.Visao.CadastrarProdutoView;
import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;
import edu.udesc.rafaelco.ericof.modelo.Produto;

/**
 *
 * @author Érico
 */
public class CadastrarProdutoController extends ProdutoController{
    
    private CadastrarProdutoView view;
    private Produto modelo;
    
    public CadastrarProdutoController(IProdutoDAO dao, CadastrarProdutoView view) {
        super(dao);
        this.view=view;
        
        ativarAcoes();
        view.popularCB_Categoria();
    }
    
    
    public CadastrarProdutoController(IProdutoDAO dao, CadastrarProdutoView view, Produto produto) {
        this(dao,view);
        this.modelo=produto;
        
        preencherFormulario(produto);
    }
    
    @Override
    public void ativarAcoes() {
        view.botaoSalvar(e->acaoSalvar());
        view.botaoLimpar(e->acaoLimpar());
    }

    private void preencherFormulario(Produto produto) {
        view.preencherCampos(produto);
    }

    public void acaoSalvar() {
        try{
        String nome =view.getNome();
        String categoria = view.getCategoria();
        String tamanho = view.getTamanho();
        float preco = view.getPreco();
        int quantidade = view.getQuantidade();
        String descricao = view.getDescricao();
        
        Produto produto = new Produto(nome, tamanho, descricao, categoria, quantidade, preco);
        
        //validação
        produto.validar();
        
        //decizão se sera paraatualizar um produto ou se sera para adicionar um
        if(modelo==null){
            dao.cadastrarProduto(produto);
            view.limparCampos();
            
            view.mostrarMensagem("Cadastrado com sucesso!");
        }
        else{
           produto.setId(modelo.getId());
           
           dao.atualizarProduto(produto);
           
           view.mostrarMensagem("Atualizado com Sucesso!");
        }
        } catch (NumberFormatException e) {
            view.mostrarMensagem("Informe um preço válido.");
        }catch(ProdutoException ex){
            view.mostrarMensagem(ex.getMessage());
        }
    }

        
    public void acaoLimpar() {
        view.limparCampos();
        
    }

    @Override
    public void ficarVisivel() {
        view.ficarVisivel();
    }
    
}
