package padroesestruturais.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Estadio {
    private List<Torcedor> assentos = new ArrayList<>();

    public void venderIngresso(String setor, int cadeira, String time, String cor, String hino) {
        // A fábrica devolve o perfil (novo ou já existente)
        PerfilTorcedor perfilPartilhado = FabricaPerfil.getPerfil(time, cor, hino);

        // Criamos um torcedor super leve só com a sua cadeira e a referência do perfil
        Torcedor torcedor = new Torcedor(setor, cadeira, perfilPartilhado);
        assentos.add(torcedor);
    }

    public int getLotacao() {
        return assentos.size();
    }

    public Torcedor getTorcedor(int index) {
        return assentos.get(index);
    }
}