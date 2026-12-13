import gerenciadores.GerenciadorLista;
import gerenciadores.GerenciadorHistorico;
import modelos.Filme;
import modelos.Serie;
import modelos.Conteudo;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorLista listaManager = new GerenciadorLista();
        GerenciadorHistorico historicoManager = new GerenciadorHistorico();

        Filme f1 = new Filme("Interestelar", "Ficção Científica", 169);
        Filme f2 = new Filme("Shrek", "Animação", 90);
        Serie s1 = new Serie("Breaking Bad", "Drama", 5);

        Conteudo[] catalogo = {f1, f2, s1};

        int opcao = 0;
        while (opcao != 6) {
            limparTela(); 
            
            System.out.println("====================================");
            System.out.println("           BSI FILMES               ");
            System.out.println("====================================");
            System.out.println("1. Ver Catálogo");
            System.out.println("2. Adicionar à Lista 'Assistir Depois'");
            System.out.println("3. Ver Minha Lista");
            System.out.println("4. Assistir a um Conteúdo");
            System.out.println("5. Ver Histórico e Estatísticas");
            System.out.println("6. Sair");
            System.out.println("====================================");
            System.out.print("Escolha uma opção: ");
            
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                scanner.next(); 
                continue;
            }

            limparTela(); 

            switch (opcao) {
                case 1:
                    System.out.println("=== CATÁLOGO ===");
                    for (int i = 0; i < catalogo.length; i++) {
                        System.out.print((i + 1) + ". ");
                        catalogo[i].exibirDetalhes();
                    }
                    break;
                case 2:
                    System.out.println("=== CATÁLOGO ===");
                    for (int i = 0; i < catalogo.length; i++) {
                        System.out.print((i + 1) + ". ");
                        catalogo[i].exibirDetalhes();
                    }
                    System.out.print("\nDigite o número do conteúdo do catálogo para adicionar: ");
                    int numCatalogo = scanner.nextInt();
                    if (numCatalogo > 0 && numCatalogo <= catalogo.length) {
                        listaManager.adicionarConteudo(catalogo[numCatalogo - 1]);
                    } else {
                        System.out.println("Opção inválida.");
                    }
                    break;
                case 3:
                    listaManager.exibirLista();
                    break;
                case 4:
                    listaManager.exibirLista();
                    System.out.print("Digite o número do conteúdo da SUA LISTA para assistir (ou 0 para cancelar): ");
                    int numAssistir = scanner.nextInt();
                    
                    if (numAssistir > 0) {
                        Conteudo escolhido = listaManager.obterConteudoDaLista(numAssistir);
                        if (escolhido != null) {
                            System.out.print("Quantos minutos assistiu? ");
                            int minutos = scanner.nextInt();
                            historicoManager.registrarReproducao(escolhido, minutos);
                            
                            if (escolhido instanceof Filme) {
                                Filme filme = (Filme) escolhido;
                                if (minutos >= filme.getDuracaoMinutos()) {
                                    filme.marcarComoConcluido();
                                    listaManager.removerConteudo(escolhido);
                                    System.out.println("-> Filme concluído e removido da lista 'Assistir Depois'!");
                                } else {
                                    System.out.println("-> Progresso salvo! O filme continua na sua lista para você terminar depois.");
                                }
                            } else if (escolhido instanceof Serie) {
                                System.out.println("-> Progresso do episódio salvo!");
                            }
                            
                        } else {
                            System.out.println("Número inválido. O conteúdo não está na tua lista.");
                        }
                    }
                    break;
                case 5:
                    historicoManager.exibirHistorico();
                    historicoManager.exibirEstatisticas();
                    break;
                case 6:
                    System.out.println("Encerrando o sistema... Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

            if (opcao != 6) {
                esperarEnter();
            }
        }
        scanner.close();
    }


    public static void limparTela() {
        try {
            String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    public static void esperarEnter() {
        System.out.println("\n[ Pressione ENTER para voltar ao menu ]");
        try {
            System.in.read();
        } catch (Exception e) {}
    }
}
