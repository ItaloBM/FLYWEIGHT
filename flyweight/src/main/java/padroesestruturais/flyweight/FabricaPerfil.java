package padroesestruturais.flyweight;

import java.util.HashMap;
import java.util.Map;

public class FabricaPerfil {
    // O Cache de perfis!
    private static Map<String, PerfilTorcedor> cache = new HashMap<>();

    public static PerfilTorcedor getPerfil(String time, String cor, String hino) {
        if (!cache.containsKey(time)) {
            // Se o perfil do time ainda não existe, criamos e guardamos no cofre
            cache.put(time, new PerfilTorcedor(time, cor, hino));
        }
        // Se já existe, apenas devolvemos a referência do perfil partilhado
        return cache.get(time);
    }

    public static int getTotalPerfisCriados() {
        return cache.size();
    }
}