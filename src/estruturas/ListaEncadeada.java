package estruturas;

public class ListaEncadeada<T> {
    private No<T> inicio;
    private int tamanho;

    public ListaEncadeada() {
        this.inicio = null;
        this.tamanho = 0;
    }

    // US01: Adicionar preservando a ordem
    public void adicionar(T elemento) {
        No<T> novoNo = new No<>(elemento);
        if (inicio == null) {
            inicio = novoNo;
        } else {
            No<T> atual = inicio;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novoNo);
        }
        tamanho++;
    }

    // US01: Remover elemento
    public boolean remover(T elemento) {
        if (inicio == null) return false;

        if (inicio.getDado().equals(elemento)) {
            inicio = inicio.getProximo();
            tamanho--;
            return true;
        }

        No<T> atual = inicio;
        while (atual.getProximo() != null) {
            if (atual.getProximo().getDado().equals(elemento)) {
                atual.setProximo(atual.getProximo().getProximo());
                tamanho--;
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }

    public T obterPorIndice(int indice) {
        if (indice < 0 || indice >= tamanho) return null;
        No<T> atual = inicio;
        for (int i = 0; i < indice; i++) {
            atual = atual.getProximo();
        }
        return atual.getDado();
    }

    public int getTamanho() {
        return tamanho;
    }
}
