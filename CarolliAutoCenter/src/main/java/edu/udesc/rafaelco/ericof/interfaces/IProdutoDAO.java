/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.udesc.rafaelco.ericof.interfaces;
import edu.udesc.rafaelco.ericof.modelo.Produto;
import java.util.List;
/**
 *
 * @author ossem
 */
public interface IProdutoDAO {
    
    boolean cadastrarProduto(Produto p);
    
    //fazer uma sobrecarga no método buscar para ter várias formas de buscar os produtos
    Produto buscar(String nome);
    
    List<Produto> buscaGeral(String termoBusca);     
    
    Produto buscar(int codigo);
    
    List<Produto> buscarCatalogo(int codBusca);
    
    List<Produto> buscarProdutoSemCatalogo();        
    
    boolean apagar(Produto p);
    
    List<Produto> buscarTodosProdutos();
    
    boolean atualizarProduto(Produto produto);
}
