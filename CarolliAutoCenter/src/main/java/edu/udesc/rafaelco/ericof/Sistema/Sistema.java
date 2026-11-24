/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udesc.rafaelco.ericof.Sistema;

import edu.udesc.rafaelco.ericof.Controlador.EstoqueController;
import edu.udesc.rafaelco.ericof.Visao.EstoqueView;
import edu.udesc.rafaelco.ericof.Visao.TelaInicial;
import edu.udesc.rafaelco.ericof.dao.Conexao;
import edu.udesc.rafaelco.ericof.dao.ProdutoDAO;
import edu.udesc.rafaelco.ericof.interfaces.IProdutoDAO;
import edu.udesc.rafaelco.ericof.modelo.Produto;

/**
 *
 * @author ossem
 */
public class Sistema {

    public static void main(String[] args){
        //assim fica mais simples, vai por mim ass.Érico =)
        IProdutoDAO dao = new ProdutoDAO();
        for(int i=1; i<=10;i++){
            String nome="Produto"+i;
            String tamanho = "175/65R14";
            String descricao = "Objetos testes";
            String categoria = "Todas";
            int qtd = 10;
            float valor = 1150.39f;
            Produto p = new Produto(nome,tamanho,descricao,categoria,qtd,valor);
            dao.cadastrarProduto(p);
        }
        
        TelaInicial telaInicial = new TelaInicial();
    }
}
