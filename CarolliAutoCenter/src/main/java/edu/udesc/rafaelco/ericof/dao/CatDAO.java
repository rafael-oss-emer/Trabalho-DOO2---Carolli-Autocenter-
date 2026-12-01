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
        String nomePadrao = catalogo.getCatalogo().trim().toLowerCase();
        if(catalogo.getId() == 0){
            //excecao
            throw new CatalogoException("Id invalido!");
        }else 
            if(filtro.contains(nomePadrao)){
                //excecao
                throw new CatalogoException("Catalogo já cadastrado!");
        }
        else{
            Catalogo catBanco = new Catalogo(catalogo.getId(),nomePadrao,catalogo.getDescricao());
            banco.put(catBanco.getId(), catBanco);
            filtro.add(catBanco.getCatalogo());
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
        String nomePadrao = catalogo.getCatalogo().trim().toLowerCase();
        if(catalogo != null){
            banco.remove(catalogo.getId());
            filtro.remove(nomePadrao);
            return true;
        }else{
            throw new CatalogoException("Catalogo não selecionado!");
        }
    }

    @Override
    public boolean editarCatalogo(Catalogo catalogoAntigo, Catalogo catalogoNovo)throws CatalogoException {
            if (catalogoAntigo == null || catalogoNovo == null || 
                catalogoAntigo.getCatalogo() == null || catalogoNovo.getCatalogo() == null ||
                catalogoAntigo.getCatalogo().isBlank() || catalogoNovo.getCatalogo().isBlank()) {
                throw new CatalogoException("Nenhum catálogo foi selecionado para editar!");
            }

            //aqui serve só pra receber o id do catalogo cadastrado
            Catalogo catalogoBanco = banco.get(catalogoAntigo.getId());
    
            if (catalogoBanco == null) {
                throw new CatalogoException("Catálogo não encontrado no banco de dados");
            }
            
            //mantem o filtro atualizado se não exisitir o catalogo
            String catalogoEditado = catalogoNovo.getCatalogo().trim().toLowerCase();
            String catalogoSelecionado = catalogoAntigo.getCatalogo().trim().toLowerCase();
            if(!catalogoEditado.equalsIgnoreCase(catalogoSelecionado)){
                if(!filtro.contains(catalogoEditado)){
                    filtro.remove(catalogoSelecionado);
                    filtro.add(catalogoEditado);
                }else{
                    throw new CatalogoException("Catálogo "+ catalogoEditado + " já existe!");
                }
            }
            //aqui atrubui as informações novas do catalogo editado
            catalogoBanco.setCatalogo(catalogoEditado);
            catalogoBanco.setDescricao(catalogoNovo.getDescricao());
            banco.put(catalogoBanco.getId(), catalogoBanco);
            return true;
    }

    @Override
    public Map<Integer, Catalogo> buscarGeral(String busca){
        String padrao = busca.trim().toLowerCase();
        
        //se o campo busca ta vazio retorna tudo
        if(padrao.isBlank()){
            return banco;
        }
        
        Map<Integer,Catalogo> saida = new HashMap();
        for(Catalogo c: banco.values()){
            if(c.getCatalogo().toLowerCase().trim().equals(padrao)){
                saida.put(c.getId(), c);
            }
        }
        return saida;
    }
}
