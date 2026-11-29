/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Controlador;

import edu.udesc.rafaelco.ericof.Excecao.CatalogoException;
import edu.udesc.rafaelco.ericof.Visao.CriarCatalogoVisao;
import edu.udesc.rafaelco.ericof.Visao.EditarCatalogoVisao;
import edu.udesc.rafaelco.ericof.interfaces.ICatalogoDAO;
import edu.udesc.rafaelco.ericof.modelo.Catalogo;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;

/**
 *
 * @author ossem
 */
public class CatalogoController {
    private EditarCatalogoVisao visao;
    private Catalogo modelo;
    private ICatalogoDAO dao;

    public CatalogoController(EditarCatalogoVisao visao, Catalogo modelo, ICatalogoDAO dao) {
        this.visao = visao;
        this.modelo = modelo;
        this.dao = dao;
        
        ativarAcoes();
        atualizarCatalogo();
    }
    
    public CatalogoController(EditarCatalogoVisao visao, ICatalogoDAO dao) {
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
        
        //isso tudo pra um novo controller
        CriarCatalogoVisao visaoCadastrar = new CriarCatalogoVisao();
        CadastrarCatalogoController cadastro = new CadastrarCatalogoController(visaoCadastrar, dao);
        cadastro.ficarVisivel();
        atualizarCatalogo();
    }
    
    private void excluirCatalogo(){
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
        }
    }
    
    private void cancelarEditar(){
        visao.setVisible(false);
    }
    
    private void ativarAcoes(){
        visao.addAtualizarCatalogo((e) -> {
            atualizarCatalogo();
        });
        visao.addCadastrarCatalogo((e) -> {
            cadastrarCatalogo();
        });
        visao.addExcluirCatalogo((e) -> {
            excluirCatalogo();
        });
        visao.addCancelarEditarCatalogo((e) -> {
            cancelarEditar();
        });
    }
    
    public void ficarVisivel() {
        visao.setVisible(true);
    }
}
