package modelos;

public class Episodio {
    private int numero;
    private String titulo;
    private boolean assistido;

    public Episodio(int numero, String titulo) {
        this.numero = numero;
        this.titulo = titulo;
        this.assistido = false;
    }

    public int getNumero() { return numero; }
    public String getTitulo() { return titulo; }
    public boolean isAssistido() { return assistido; }
    public void marcarAssistido() { this.assistido = true; }
}
