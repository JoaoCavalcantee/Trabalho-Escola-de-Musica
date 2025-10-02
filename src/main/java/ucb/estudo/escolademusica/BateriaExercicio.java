package ucb.estudo.escolademusica;

public class BateriaExercicio extends InstrumentoMusical {

    private int numeroPecas;

    public BateriaExercicio(String nome, String material, int pecas) {
        super(nome, material);
        this.numeroPecas = pecas;
    }

    @Override
    public void tocar() {
        System.out.println("Marcando o ritmo na " + nome + " com " + numeroPecas + " peças");
        System.out.println("Boom! Tss!");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensão das peles dos tambores");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de peças: " + numeroPecas);
    }
}
