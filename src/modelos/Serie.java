package modelos;
import java.util.ArrayList;
import java.util.List;

public class Serie extends Conteudo {
    private int temporadas;
    private List<Episodio> episodios; 

    public Serie(String titulo, String genero, int temporadas) {
        super(titulo, genero);
        this.temporadas = temporadas;
        this.episodios = new ArrayList<>();
    }

    public void adicionarEpisodio(Episodio ep) {
        episodios.add(ep);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("[Série] " + getTitulo() + " | Género: " + getGenero() + " | Temporadas: " + temporadas);
    }
}
