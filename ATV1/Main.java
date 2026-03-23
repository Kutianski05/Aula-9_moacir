package ATV1;

import java.util.ArrayList;

class Main {
    public static void main(String[] args){
        ArrayList<Forma> formas = new ArrayList();

        formas.add(new Retangulo(2, 3));
        formas.add(new Circulo(2));
        formas.add(new Retangulo(3, 2));
        formas.add(new Circulo(2));
        double soma = 0;
        
        for(Forma f : formas){
           soma += f.area();
        }

        System.out.println("Soma das areas: " + soma);
    }
}
