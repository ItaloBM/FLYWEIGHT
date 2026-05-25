package sempadrao.flyweight;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class EstadioPesadoTest {

    @Test
    void deveCriarMilharesDeObjetosPesados() {
        List<TorcedorPesado> arquibancada = new ArrayList<>();

        // Criando 10.000 torcedores do Flamengo
        // Repare que as strings "Flamengo", "Rubro-Negro" e o hino estão sendo
        // duplicadas 10.000 vezes na memória do computador inutilmente!
        for (int i = 0; i < 10000; i++) {
            arquibancada.add(new TorcedorPesado("Flamengo", "Rubro-Negro", "Uma vez Flamengo...", "Norte", i));
        }

        assertEquals(10000, arquibancada.size());
        assertEquals("Cadeira 500 no Norte ocupada por torcedor do Flamengo", arquibancada.get(500).exibirTorcedor());
    }
}