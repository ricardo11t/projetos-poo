package modules;

public class Livro extends ItemBiblioteca implements Emprestavel {
    private String autor;

    public Livro(String id, String titulo, String autor) {
        super(id, titulo);
        this.autor = autor;
    }

    public void emprestar() {
        System.out.println("Livro emprestado.");
    }

    public void devolver() {
        System.out.println("Livro devolvido.");
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
