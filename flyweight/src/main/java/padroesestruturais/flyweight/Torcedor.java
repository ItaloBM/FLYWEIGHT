package padroesestruturais.flyweight;

public class Torcedor {
    private String setor;
    private int cadeira;
    private PerfilTorcedor perfil; // Aponta para o objeto partilhado!

    public Torcedor(String setor, int cadeira, PerfilTorcedor perfil) {
        this.setor = setor;
        this.cadeira = cadeira;
        this.perfil = perfil;
    }

    public String exibirLugar() {
        return "Cadeira " + cadeira + " no " + setor + " (" + perfil.getTime() + ")";
    }
}