/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.controlador;

import edu.udesc.rafaelco.ericof.Controlador.ProdutoController;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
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
    private ICatalogoDAO dao;
    
    public AdicionarCatalogoControlador(ICatalogoDAO dao,Produto p,AdicionarCatalogoVisao visao, boolean ehEditavel) {
        this.modelo = p;
        this.visao = visao;
        this.dao = dao;
        visao.popularCatalgo();
        ativarAcoes();
    }
    
        
    
    
    public void ativarAcoes() {
        System.out.println("sem funcionar os botões");
    }
    
    public void ficarVisivel() {
        visao.setVisible(true);
    }
    
    
    
    
}
