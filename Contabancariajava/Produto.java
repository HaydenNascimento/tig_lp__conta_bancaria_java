
/**
 * Escreva uma descrição da classe Produto aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class Produto
{
    //Vars de insyancia
    private String nome;
    private double preço;
    private int quantidade;
    
    public Produto(String nome, double preço, int quatidade) {
        this.nome = this.nome;
        this.preço = preço;
        this.quantidade = quantidade;
    }
    
    public String getNome(){
        return this.nome;
    }
    
    public void setNome(String novoNome){
        this.nome = novoNome;
    }
    
    public double getPreço(){
        return this.preço;
    }
    
    public void setPreço(double novoPreço){
        this.preço = novoPreço;
    }
    
    public int getQuantidade(){
        return this.quantidade;
    }
    
    public void setQuantidade(int novaQuantidade){
        this.quantidade = novaQuantidade;
    }
    
    
}