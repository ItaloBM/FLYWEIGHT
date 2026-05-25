package padroesestruturais.flyweight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EstadioFlyweightTest {

    @Test
    void deveEconomizarMemoriaCompartilhandoPerfis() {
        Estadio maracana = new Estadio();

        // 1. Entram 50.000 torcedores do Flamengo
        for (int i = 1; i <= 50000; i++) {
            maracana.venderIngresso("Norte", i, "Flamengo", "Rubro-Negro", "Uma vez Flamengo...");
        }

        // 2. Entram 50.000 torcedores do Vasco
        for (int i = 1; i <= 50000; i++) {
            maracana.venderIngresso("Sul", i, "Vasco", "Branco e Preto", "Vamos todos cantar de coração...");
        }

        // Temos 100.000 pessoas no estádio!
        assertEquals(100000, maracana.getLotacao());

        // A GRANDE PROVA DO PADRÃO:
        // Mesmo tendo 100.000 ingressos vendidos, a fábrica SÓ CRIOU 2 PERFIS na memória!
        assertEquals(2, FabricaPerfil.getTotalPerfisCriados());

        // Testando um torcedor aleatório
        assertEquals("Cadeira 10 no Norte (Flamengo)", maracana.getTorcedor(9).exibirLugar());
        assertEquals("Cadeira 10 no Sul (Vasco)", maracana.getTorcedor(50009).exibirLugar());
    }
}