package padroesestruturais.flyweight;

public class PerfilTorcedor {
    private String time;
    private String corCamisa;
    private String hino;

    public PerfilTorcedor(String time, String corCamisa, String hino) {
        this.time = time;
        this.corCamisa = corCamisa;
        this.hino = hino;
    }

    public String getTime() { return time; }
    public String cantarHino() { return hino; }
}