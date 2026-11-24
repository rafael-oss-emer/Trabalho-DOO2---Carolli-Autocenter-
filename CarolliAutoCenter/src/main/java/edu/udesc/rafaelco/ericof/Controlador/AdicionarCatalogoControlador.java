/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.controlador;

import edu.udesc.rafaelco.ericof.Controlador.ProdutoController;
import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import edu.udesc.rafaelco.ericof.visao.AdicionarCatalogoVisao;

/**
 *
 * @author ossem
 */
public class AdicionarCatalogoControlador extends ProdutoController{
    private Catalogo modelo;
    private AdicionarCatalogoVisao visao;
   
    public AdicionarCatalogoControlador(IProdutoDAO dao,Catalogo c,AdicionarCatalogoVisao visao) {
        super(dao);
        this.modelo = c;
        this.visao = visao;
    }

    @Override
    public void ativarAcoes() {
        System.out.println("sem funcionar os botões");
    }

    @Override
    public void ficarVisivel() {
        visao.setVisible(true);
    }
    
    
    
    
}
