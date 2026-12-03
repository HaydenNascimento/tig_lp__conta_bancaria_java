import java.util.ArrayList;
/**
 * Escreva uma descrição da classe Loja aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class Loja
{
    // variáveis de instância 
    private ArrayList<Produto> produtos;
    
    public Loja(){
        this.produtos = new ArrayList <Produto>();
    }
    
    public void adicionarProduto(Produto produto){
        this.produtos.add(produto);
    }
}