/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.modelo;

import edu.udesc.rafaelco.ericof.Excecao.ProdutoException;

/**
 *
 * @author ossem&Erico
 */
public class Produto implements Comparable<Produto>{
    private int id;
    private String nome;
    private String tamanho;
    private String descricao;
    private String categoria;
    private int quantidade;
    
    private int fkCatalogo; 
    
    private float valor = 0.00f;
    
    //serve apenas para os teste em memória
    public Produto(int id, String nome, String tamanho, String descricao, String categoria, int quantidade, float valor, int fkCatalogo) {
        this.id = id;
        this.nome = nome;
        this.tamanho = tamanho;
        this.valor = valor;
        this.descricao=descricao;
        this.categoria=categoria;
        this.quantidade=quantidade;
        
        this.fkCatalogo = 1;
    }
    
    //esse construtor apenas pra quando vir de banco de dados
    public Produto(int id, String nome, String tamanho, String descricao, String categoria, int quantidade, float valor) {
        this.id = id;
        this.nome = nome;
        this.tamanho = tamanho;
        this.valor = valor;
        this.descricao=descricao;
        this.categoria=categoria;
        this.quantidade=quantidade;
    }
    
    public Produto( String nome, String tamanho,String descricao, String categoria, int quantidade,float valor) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.valor = valor;
        this.descricao=descricao;
        this.categoria=categoria;
        this.quantidade=quantidade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTamanho() {
        return tamanho;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getQuantidade() {
        return quantidade;
    }
    
    public float getValor() {
        return valor;
    }
    
    public int getFkCatalogo() {
        return fkCatalogo;
    }

    public void setFkCatalogo(int fkCatalogo) {
        this.fkCatalogo = fkCatalogo;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
    public void setValor(float valor) {
        this.valor = valor;
    }

    public void validar() throws ProdutoException{
        
        if(nome==null||nome.isBlank())
            throw new ProdutoException("Nome esta vazio!");
         
         if(tamanho==null||tamanho.isBlank())
             throw new ProdutoException("Tamanho esta vazio!");
         
         if(categoria==null|| categoria.isBlank())
             throw new ProdutoException("Selecione uma categoria");
         
         if(!Float.isFinite(valor)||valor<=0)
             throw new ProdutoException("O valor deve ser maior que zero");
         
         if(quantidade<0)
             throw new ProdutoException("A quantidade não pode ser negativa");
         
    }

    @Override
    public int compareTo(Produto o) {
        return this.nome.compareTo(o.getNome());
    }
    
    //exibir no catalogo
    @Override
    public String toString() {
        return "Produto{" + "id=" + id + ", nome=" + nome + ", tamanho=" + tamanho + ", descricao=" + descricao + ", categoria=" + categoria + ", quantidade=" + quantidade + ", valor=" + valor + '}';
    }
    
    
}
