/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.modelo;

/**
 *
 * @author ossem
 */
public class Catalogo extends Produto{
    private String catalogo;
    public Catalogo(String nome, String tamanho, String descricao, String categoria, int quantidade, float valor, String catalogo) {
        super(nome, tamanho, descricao, categoria, quantidade, valor);
        this.catalogo = catalogo;
    }
    public Catalogo(int id,String nome, String tamanho, String descricao, String categoria, int quantidade, float valor, String catalogo) {
        super(id,nome, tamanho, descricao, categoria, quantidade, valor);
        this.catalogo = catalogo;
    }
    
        
        

    public String getCatalogo() {
        return catalogo;
    }
    
    
    
    
    
}
