package ucb.estudo.escolademusica;

public class ViolaoExercicio extends InstrumentoMusical {

    private int numeroCordas;

    public ViolaoExercicio(String nome, String material, int numeroCordas) {
        super(nome, material);
        this.numeroCordas = numeroCordas;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando notas suaves com: " + nome + " com " + numeroCordas + " cordas.");
        System.out.println("Dedilhando uma melodia romântica.");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Afinando as " + numeroCordas + " cordas.");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de cordas: " + numeroCordas);
    }
}