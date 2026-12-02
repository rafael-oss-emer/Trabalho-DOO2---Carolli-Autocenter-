/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.Visao.CadastrarCatalogoView;
import edu.udesc.rafaelco.ericof.Visao.ManterCatalogoView;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.JOptionPane;

/**
 *
 * @author ossem
 */
public class ManterCatalogoController {
    private ManterCatalogoView visao;
    private Catalogo modelo;
    private ICatalogoDAO dao;

    public ManterCatalogoController(ManterCatalogoView visao, Catalogo modelo, ICatalogoDAO dao) {
        this.visao = visao;
        this.modelo = modelo;
        this.dao = dao;
        
        ativarAcoes();
        atualizarCatalogo();
    }
    
    public ManterCatalogoController(ManterCatalogoView visao, ICatalogoDAO dao) {
        this.visao = visao;
        this.dao = dao;
        
        ativarAcoes();
        atualizarCatalogo();
    }
    
    private void atualizarCatalogo(){
        //recuperar os catalogo
        Map<Integer,Catalogo> lista = dao.buscarTodos();    
        
        //limpar a tabela
        visao.limparTabela();
        
        //reconstroir
        lista.forEach((id,modelo)->{
            Object[] tabela = {
                modelo.getId(),
                modelo.getCatalogo()
            };
            visao.addLinha(tabela);
        });
    }
    
    private void cadastrarCatalogo(){
        
        //instancia um novo controller pois tem tela nova
        CadastrarCatalogoView visaoCadastrar = new CadastrarCatalogoView();
        CadastrarCatalogoController cadastro = new CadastrarCatalogoController(visaoCadastrar, dao,false);
        cadastro.ficarVisivel();
    }
    
    private void editarCatalogo() throws CatalogoException{
        //seleciona linha
        int linha = visao.getLinhaSelecionada();
        
        //verificia se tá selecionada
        if(linha > 0){
            modelo = dao.buscar(linha);
            
            //instancia a tela de criar catalogo com as informações e passa ehEditar por conta da ação do botão 
            CadastrarCatalogoView visaoCadastrar = new CadastrarCatalogoView();
            CadastrarCatalogoController cadastro = new CadastrarCatalogoController(visaoCadastrar,modelo, dao,true);
            cadastro.ficarVisivel();
        }else{
              throw new CatalogoException("Nenhum catalogo selecionado!");
            }
    }
    
    private void excluirCatalogo() throws CatalogoException{
        //seleciona linha
        int linha = visao.getLinhaSelecionada();
        
        //verificia se tá selecionada
        if(linha > 0){
            modelo = dao.buscar(linha);
            
            //pergunta se realmente deseja exluir o catalogo
            int resposta = JOptionPane.showConfirmDialog(
            null,
            "Confirmar exclusão do catálogo: " + modelo.getCatalogo() + "?",
            "Confirmação",
            JOptionPane.YES_NO_OPTION
            );
            //apagar
            if (resposta == JOptionPane.YES_OPTION) {
                try {
                    //exclui do banco
                    dao.excluirCatalogo(modelo);
                    //retorna que excluiu com sucesso
                    JOptionPane.showMessageDialog(null, "Catálogo excluído com sucesso!");
                } catch (CatalogoException ex) {
                    //retorna que excluiu com sucesso
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }else {
                //se clicar no não ou no x pra fechar
                JOptionPane.showMessageDialog(null, "Exclusão cancelada.");
            }
        }else{
            throw new CatalogoException("Nenhum catalogo selecionado!");
        }
    }
    
    private void pesquisarCatalogo() throws CatalogoException{
        //resgata o que foi inserido no campo
        String pesquisa = visao.getPesquisa();
        //procura no banco
        Map<Integer,Catalogo> catalogosAchados = dao.buscarGeral(pesquisa);
        //retorna se encontrar
        if(catalogosAchados.isEmpty()){
            //exceção
            throw new CatalogoException("Nenhum catalogo encontrado ou relacionado ao termo de busca!");
        }
        //limpar a tabela
        visao.limparTabela();
        
        //reconstroir
        catalogosAchados.forEach((id,modelo)->{
            Object[] tabela = {
                modelo.getId(),
                modelo.getCatalogo()
            };
            visao.addLinha(tabela);
        });
    }
    
    
    private void ativarAcoes(){
        visao.addAtualizarCatalogo((e) -> {
            atualizarCatalogo();
        });
        visao.addCadastrarCatalogo((e) -> {
            cadastrarCatalogo();
        });
        visao.addExcluirCatalogo((e) -> {
            try {
                excluirCatalogo();
            } catch (CatalogoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
        visao.addEditarCatalogo((e) -> {
            try {
                editarCatalogo();
            } catch (CatalogoException ex){
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
        visao.addPesquisarCatalogo((e) -> {
            try {
                pesquisarCatalogo();
            } catch (CatalogoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
    }
    
    public void ficarVisivel() {
        visao.setVisible(true);
    }
}
