/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.modelo;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;

/**
 *
 * @author ossem
 */
public class Catalogo{
    private int id;
    private String catalogo;
    private String descricao;
    private static int geradorCodigo = 1;
    
    public Catalogo(String catalogo, String descricao){
        this.catalogo = catalogo;
        this.descricao = descricao;
        this.id = geradorCodigo++;
    }
    
    public Catalogo(int id, String catalogo, String descricao){
        this.catalogo = catalogo;
        this.descricao = descricao;
        this.id = id;
    }

    public int getId() {
        return id;
    }    
    public String getCatalogo() {
        return catalogo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setCatalogo(String catalogo) {
        this.catalogo = catalogo;
    }

    public void validar() throws CatalogoException{
        if(this.catalogo.isBlank()){
            //exceção
            throw new CatalogoException("Catalogo não pode estar vazio!");
        }
    }    
    public String toString(){
        return getCatalogo();
    }
}
