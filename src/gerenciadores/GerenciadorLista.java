package gerenciadores;

import estruturas.ListaEncadeada;
import modelos.Conteudo;

public class GerenciadorLista {
    private ListaEncadeada<Conteudo> listaAssistirDepois;

    public GerenciadorLista() {
        listaAssistirDepois = new ListaEncadeada<>();
    }

    // US01/ST2: Inserir preservando a ordem
    public void adicionarConteudo(Conteudo conteudo) {
        listaAssistirDepois.adicionar(conteudo);
        System.out.println("-> '" + conteudo.getTitulo() + "' adicionado à lista 'Assistir Depois'.");
    }

    // US01/ST3: Remover conteúdo da lista
    public void removerConteudo(Conteudo conteudo) {
        boolean removido = listaAssistirDepois.remover(conteudo);
        if (removido) {
            System.out.println("-> '" + conteudo.getTitulo() + "' removido da lista.");
        } else {
            System.out.println("-> Conteúdo não encontrado na lista.");
        }
    }

    // US02: Reorganizar a lista (Tirar de uma posição e colocar no topo/início, por exemplo)
    public void moverParaTopo(Conteudo conteudo) {
        boolean removido = listaAssistirDepois.remover(conteudo);
        if (removido) {
            ListaEncadeada<Conteudo> novaLista = new ListaEncadeada<>();
            novaLista.adicionar(conteudo);
            
            for (int i = 0; i < listaAssistirDepois.getTamanho(); i++) {
                novaLista.adicionar(listaAssistirDepois.obterPorIndice(i));
            }
            this.listaAssistirDepois = novaLista;
            System.out.println("-> '" + conteudo.getTitulo() + "' movido para o topo da lista!");
        } else {
            System.out.println("-> Conteúdo não encontrado para reorganizar.");
        }
    }

    public void exibirLista() {
        System.out.println("\n=== MINHA LISTA: ASSISTIR DEPOIS ===");
        if (listaAssistirDepois.getTamanho() == 0) {
            System.out.println("A lista está vazia.");
            return;
        }
        for (int i = 0; i < listaAssistirDepois.getTamanho(); i++) {
            Conteudo c = listaAssistirDepois.obterPorIndice(i);
            System.out.println((i + 1) + ". " + c.getTitulo() + " (" + c.getGenero() + ")");
        }
        System.out.println("====================================\n");
    }

    // Método para a US03: Obter um item da lista pelo número digitado no menu
    public Conteudo obterConteudoDaLista(int numeroMenu) {
        if (numeroMenu > 0 && numeroMenu <= listaAssistirDepois.getTamanho()) {
            return listaAssistirDepois.obterPorIndice(numeroMenu - 1);
        }
        return null;
    }
}
