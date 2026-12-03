
/**
 * Escreva uma descrição da classe LojaTeste aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class LojaTeste
{
    public static void main(String[] args){
        //criar uma loja
        Loja l1 = new Loja();
        //criar um produto
        Produto p1 = new Produto("Gabardine", 150.00, 101);
        //adicionar o produto à loja
        l1.adicionarProduto(p1);
        //criar um produto
        Produto p2 = new Produto("Jordan", 100.00, 12);
        //adicionar o produto à loja
        l1.adicionarProduto(p2);
        
         //criar uma loja
        Loja l2 = new Loja();
    }
}