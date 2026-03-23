package ATV3;

import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        ArrayList<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Brinquedo", 3, 2.50));
        produtos.add(new Produto("Fone", 5, 5));
        produtos.add(new Produto("Brinco", 6, 10));
        produtos.add(new Produto("Jogos", 10, 6.50));


        for(Produto p : produtos){
            System.out.println(p);
        }

    }
}
