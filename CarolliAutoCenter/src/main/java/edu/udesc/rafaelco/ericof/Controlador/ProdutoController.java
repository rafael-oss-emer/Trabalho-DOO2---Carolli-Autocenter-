/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;

/**
 *
 * @author Érico
 */
public abstract class ProdutoController {
    
    protected final IProdutoDAO dao;

    public ProdutoController(IProdutoDAO dao) {
        this.dao = dao;
    }
    
    public abstract void ativarAcoes();
    
    public abstract void ficarVisivel();
    

    
}
