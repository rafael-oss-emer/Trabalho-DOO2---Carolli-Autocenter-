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
    
    //enum de contruçao pode ser R,D,-,B
    // altura lateral é descrita em porcentagem ex: 175/65R14 onde 65 é 65%*175
    // 14 é o raio
    Produto buscar(int larguraBanda, int alturaLateral, char construcao, int diametroInterno);
    
    Produto buscar(int codigo);
    
    Produto buscar(float valorMin, float ValorMax);
    
    boolean apagar(Produto p);
    
    List<Produto> buscarTodosProdutos();
}
