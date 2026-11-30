/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.udesc.rafaelco.ericof.interfaces;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author ossem
 */
public interface ICatalogoDAO {
    public boolean cadastrarCatalogo(Catalogo catalogo) throws CatalogoException;
    public boolean excluirCatalogo(Catalogo catalogo)throws CatalogoException;
    public boolean editarCatalogo(Catalogo catalogoAntigo, Catalogo catalogoNovo)throws CatalogoException;
    public Catalogo buscar(int id);
    public Map<Integer, Catalogo> buscarTodos();
    public Set<String> listarTiposUnicos();
    public Map<Integer, Catalogo> buscarGeral(String busca);
}
