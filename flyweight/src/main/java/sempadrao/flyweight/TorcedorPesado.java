package sempadrao.flyweight;

public class TorcedorPesado {
    // O PROBLEMA: Todos os atributos estão na mesma classe.
    // Se criarmos 100 mil instâncias, o time, a cor e o hino serão repetidos 100 mil vezes na memória.
    private String time;
    private String corCamisa;
    private String hino;

    private String setor;
    private int cadeira;

    public TorcedorPesado(String time, String corCamisa, String hino, String setor, int cadeira) {
        this.time = time;
        this.corCamisa = corCamisa;
        this.hino = hino;
        this.setor = setor;
        this.cadeira = cadeira;
    }

    public String exibirTorcedor() {
        return "Cadeira " + cadeira + " no " + setor + " ocupada por torcedor do " + time;
    }
}