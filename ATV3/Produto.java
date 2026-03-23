package ATV3;

class Produto  {
    private String nome;
    private int qtd;
    private double preco;

    Produto(String nome, int qtd, double preco){
        this.nome = nome;
        this.qtd = qtd;
        this.preco = preco;
    }

    @Override
    public String toString(){
        return "Produto: " + nome + ", Quantidade: " + qtd + ", Preco: " + preco;
    }
}
