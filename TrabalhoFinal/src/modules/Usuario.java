package modules;

public class Usuario {
    private Livro[] livrosEmprestados;

    public Livro[] getLivrosEmprestados() {
        return livrosEmprestados;
    }

    public void setLivrosEmprestados(Livro[] livrosEmprestados) {
        this.livrosEmprestados = livrosEmprestados;
    }
}
