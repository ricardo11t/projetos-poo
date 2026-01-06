package modules;

public class DVD extends ItemBiblioteca {
    private String duracao;

    public DVD(String id, String titulo, String duracao) {
        super(id, titulo);
        this.duracao = duracao;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }
}
