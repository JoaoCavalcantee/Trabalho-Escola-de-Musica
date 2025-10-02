package ucb.estudo.escolademusica;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class EscolaMusica {
    public static void main(String[] args) {
        System.out.println("Iniciando orquestra:");
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        InstrumentoMusical[] banda = new InstrumentoMusical[4];
        banda[0] = new ViolaoExercicio("Violão Clássico", "Madeira", 6);
        banda[1] = new PianoExercicio("Piano de Cauda", "Madeira e metal", 88);
        banda[2] = new BateriaExercicio("Bateria Acústica", "Madeira e Metal", 5);
        banda[3] = new SaxofoneExercicio("Saxofone", "Latão", "Alto");

        EscolaMusica em = new EscolaMusica();
        em.apresentar(banda);
    }

    public void apresentar(InstrumentoMusical[] banda) {
        System.out.println("A ORQUESTRA VAI COMEÇAR!");

        System.out.println("Afinação dos instrumentos:");
        for (InstrumentoMusical instrumento : banda) {
            instrumento.afinar();
        }

        System.out.println("Instrumentos começaram a tocar:");
        for (InstrumentoMusical instrumento : banda) {
            instrumento.tocar();
        }

        for (int i = 0; i < banda.length; i++) {
            System.out.println("Instrumento musical " + (i + 1) + ":");
            banda[i].mostrarInformacoes();
            banda[i].tocar();
            System.out.println();
        }
    }
}