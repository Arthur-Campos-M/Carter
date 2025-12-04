/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package telas;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Arthur
 */
public class dadosCarrinho {
    private List<dadosProdutos> produtos = new ArrayList<>();

    public void adicionarProduto(dadosProdutos p) {
        produtos.add(p);
    }

    public void removerProduto(dadosProdutos p) {
        produtos.remove(p);
    }

    public List<dadosProdutos> listarProdutos() {
        return produtos;
    }

    public double calcularTotal() {
        double total = 0;
        for (dadosProdutos p : produtos) {
            total += Double.parseDouble(p.getPreco());
        }
        return total;
    }
}
