/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.dao;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author ossem
 */
public class CatDAO implements ICatalogoDAO {
    private static Map<Integer,Catalogo> banco = new HashMap();
    private static Set<String> filtro = new HashSet();
    
    @Override
    public boolean cadastrarCatalogo(Catalogo catalogo) throws CatalogoException{
        if(catalogo.getId() == 0){
            //excecao
            throw new CatalogoException("Id invalido!");
        }else 
            if(filtro.contains(catalogo.getCatalogo())){
                //excecao
                throw new CatalogoException("Catalogo já cadastrado!");
        }
        else{
            banco.put(catalogo.getId(), catalogo);
            filtro.add(catalogo.getCatalogo());
            return true;
        }
    }

    @Override
    public Catalogo buscar(int id) {
        Catalogo saida = banco.get(id);
        return saida;
    }

    @Override
    public Map<Integer,Catalogo> buscarTodos() {
        return banco;
    }

    @Override
    public Set<String> listarTiposUnicos() {
        return filtro;
    }

    @Override
    public boolean excluirCatalogo(Catalogo catalogo)throws CatalogoException{
        if(catalogo != null){
            banco.remove(catalogo.getId());
            filtro.remove(catalogo);
            return true;
        }else{
            throw new CatalogoException("Catalogo não selecionado!");
        }
    }

    @Override
    public boolean editarCatalogo(Catalogo catalogoAntigo, Catalogo catalogoNovo)throws CatalogoException {
           if((catalogoAntigo.getCatalogo().equalsIgnoreCase("")) || (catalogoNovo.getCatalogo().equalsIgnoreCase(""))){
               throw new CatalogoException("Nenhum catalogo foi selecionado para editar!");
           }
            //aqui serve só pra receber o id do catalogo cadastrado
            Catalogo catalogoBanco = banco.get(catalogoAntigo.getId());
    
            if (catalogoBanco == null) {
                throw new CatalogoException("Catálogo não encontrado no banco de dados!");
            }
            
            //aqui atrubui as informações novas do catalogo editado
            catalogoBanco.setCatalogo(catalogoNovo.getCatalogo());
            catalogoBanco.setDescricao(catalogoNovo.getDescricao());
            banco.put(catalogoBanco.getId(), catalogoBanco);
            return true;
           
    }
    
}
