/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.modelo;

/**
 *
 * @author ossem
 */
public class Catalogo{
    private int id;
    private String catalogo;
    private static int geradorCodigo =0;
    
    public Catalogo(int id, String catalogo){
        this.catalogo = catalogo;
        this.id = geradorCodigo++;
    }

    public int getId() {
        return id;
    }    
    public String getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(String catalogo) {
        this.catalogo = catalogo;
    }    
}
