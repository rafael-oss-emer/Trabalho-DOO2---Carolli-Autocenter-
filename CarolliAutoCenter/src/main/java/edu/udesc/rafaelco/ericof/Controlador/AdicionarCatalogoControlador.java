/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.controlador;

import edu.udesc.rafaelco.ericof.Controlador.ProdutoController;
import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;
import edu.udesc.rafaelco.ericof.modelo.Produto;
import edu.udesc.rafaelco.ericof.visao.AdicionarCatalogoVisao;

/**
 *
 * @author ossem
 */
public class AdicionarCatalogoControlador{
    private Produto modelo;
    private AdicionarCatalogoVisao visao;
    private final IProdutoDAO dao;
    
    public AdicionarCatalogoControlador(IProdutoDAO dao,Produto p,AdicionarCatalogoVisao visao, boolean ehEditavel) {
        this.dao = dao;
        this.modelo = p;
        this.visao = visao;
    }
    
    public void ativarAcoes() {
        System.out.println("sem funcionar os botões");
    }
    
    public void ficarVisivel() {
        visao.setVisible(true);
    }
    
    
    
    
}
