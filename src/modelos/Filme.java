package modelos;

public class Filme extends Conteudo {
    private int duracaoMinutos;
    private boolean concluido;

    public Filme(String titulo, String genero, int duracaoMinutos) {
        super(titulo, genero);
        this.duracaoMinutos = duracaoMinutos;
        this.concluido = false;
    }

    public void marcarComoConcluido() { this.concluido = true; }

    public int getDuracaoMinutos() { return duracaoMinutos; }

    @Override
    public void exibirDetalhes() {
        System.out.println("[Filme] " + getTitulo() + " | Género: " + getGenero() + " | Duração: " + duracaoMinutos + " min");
    }
}
