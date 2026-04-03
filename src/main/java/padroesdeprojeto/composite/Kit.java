
package padroesdeprojeto.composite;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gleisy
 */
public class Kit implements ItemLoja{// elemento composto
    
    private final String nome;
    private final List<ItemLoja> produto = new ArrayList<>();

    public Kit(String nome) {
        this.nome = nome;
    }
    
    
    
    public void adicionar(ItemLoja item){
        produto.add(item);
    }
    
    public void remover(ItemLoja item){
        produto.remove(item);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getPreco() {//deve somar os preços de todos os itens do kit
        double soma = 0;
        for(ItemLoja produtos : produto){
            soma+=produtos.getPreco();
        }
        return soma;
    }

    @Override
    public void exibir(String prefixo) {//deve:1. imprimir o nome do kit  2. percorrer todos os itens internos chamando exibir(...)3. respeitar a indentação com o prefixo: <prefixo>+ Kit: <nome> | Total: R$ <precoTotal>
        System.out.println(prefixo + "+ Kit:"+ this.getNome()+" | Total: R$ "+ this.getPreco());
        for(ItemLoja produtos : produto){
            produtos.exibir(prefixo+"  ");
        }
    }
}
