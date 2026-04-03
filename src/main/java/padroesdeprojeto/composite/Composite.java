
package padroesdeprojeto.composite;

/**
 *
 * @author gleisy
 */
public class Composite {

    public static void main(String[] args) {
        Produto p1 =new Produto("mouse",80);
        Produto p2 =new Produto("teclado",150);
        Produto p3 =new Produto("monitor",900);
        Produto p4 =new Produto("mousepad",40);
        
        Kit perifericos = new Kit("perifericos");
        perifericos.adicionar(p1);
        perifericos.adicionar(p2);
        perifericos.adicionar(p4);
        
        Kit setup = new Kit("setup");
        setup.adicionar(p3);
        setup.adicionar(perifericos);
        
        setup.exibir("  ");
        
        
    }
}
