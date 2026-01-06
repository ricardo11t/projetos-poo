package modules;

public class Computador {
    private PlacaMae placaMae;
    private Processador processador;
    private MemoriaRam memoriaRam;

    public Computador(PlacaMae placaMae, Processador processador, MemoriaRam memoriaRam) {
        this.placaMae = placaMae;
        this.processador = processador;
        this.memoriaRam = memoriaRam;
    }

    public void exibirConfiguracao() {
        placaMae.exibirDetalhes();
        processador.exibirDetalhes();
        memoriaRam.exibirDetalhes();
    }
}
