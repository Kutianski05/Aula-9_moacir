package ATV2;

import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        ArrayList<Veiculo> veiculos = new ArrayList<>();
        
        veiculos.add(new Carro());
        veiculos.add(new Carro());
        veiculos.add(new Bicicleta());
        veiculos.add(new Bicicleta());

        for(Veiculo v : veiculos){
            v.mover();
        }
    }
}
