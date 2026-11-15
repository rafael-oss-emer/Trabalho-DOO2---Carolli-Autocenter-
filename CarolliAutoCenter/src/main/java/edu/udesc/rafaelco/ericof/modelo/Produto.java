/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.modelo;

/**
 *
 * @author ossem
 */
public class Produto {
    private int id;
    private String nome;
    private String tamanho;
    private float valor = 0.00f;
    
    //esse construtor apenas pra quando vir de banco de dados
    public Produto(int id, String nome, String tamanho, float valor) {
        this.id = id;
        this.nome = nome;
        this.tamanho = tamanho;
        this.valor = valor;
    }
    
    public Produto( String nome, String tamanho, float valor) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.valor = valor;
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

    public float getValor() {
        return valor;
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

    public void setValor(float valor) {
        this.valor = valor;
    } 
    
}
