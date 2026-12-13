package modelos;

public abstract class Conteudo {
    private String titulo;
    private String genero;

    public Conteudo(String titulo, String genero) {
        this.titulo = titulo;
        this.genero = genero;
    }

    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }

    public abstract void exibirDetalhes();
}
