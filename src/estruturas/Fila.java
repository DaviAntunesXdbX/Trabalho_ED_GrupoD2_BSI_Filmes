package estruturas;

public class Fila<T> {
    private No<T> frente;
    private No<T> tras;
    private int tamanho;

    public Fila() {
        this.frente = null;
        this.tras = null;
        this.tamanho = 0;
    }

    public void enfileirar(T elemento) {
        No<T> novoNo = new No<>(elemento);
        if (tras == null) {
            frente = tras = novoNo;
        } else {
            tras.setProximo(novoNo);
            tras = novoNo;
        }
        tamanho++;
    }

    public T desenfileirar() {
        if (frente == null) return null;
        T elemento = frente.getDado();
        frente = frente.getProximo();
        if (frente == null) {
            tras = null;
        }
        tamanho--;
        return elemento;
    }

    public T espiar() {
        if (frente == null) return null;
        return frente.getDado();
    }

    public boolean estaVazia() {
        return frente == null;
    }
}
