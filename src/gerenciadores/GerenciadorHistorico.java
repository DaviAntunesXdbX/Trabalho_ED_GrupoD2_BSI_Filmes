package gerenciadores;

import modelos.Conteudo;
import modelos.RegistroHistorico;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GerenciadorHistorico {
    private List<RegistroHistorico> historico;
    private Map<String, Integer> estatisticasGenero;
    private int totalMidiasConsumidas;
    private int tempoTotalAssistido;

    public GerenciadorHistorico() {
        this.historico = new ArrayList<>();
        this.estatisticasGenero = new HashMap<>();
        this.totalMidiasConsumidas = 0;
        this.tempoTotalAssistido = 0;
    }

    // US04 e US05: Registar reprodução e atualizar progresso/estatísticas
    public void registrarReproducao(Conteudo conteudo, int tempoAssistido) {
        RegistroHistorico registro = new RegistroHistorico(conteudo, tempoAssistido);
        historico.add(registro);
        
        totalMidiasConsumidas++;
        tempoTotalAssistido += tempoAssistido;

        String genero = conteudo.getGenero();
        estatisticasGenero.put(genero, estatisticasGenero.getOrDefault(genero, 0) + tempoAssistido);

        System.out.println("-> Reprodução de '" + conteudo.getTitulo() + "' registada no histórico!");
    }

    // US07: Consultar histórico
    public void exibirHistorico() {
        System.out.println("\n=== HISTÓRICO DE REPRODUÇÃO ===");
        if (historico.isEmpty()) {
            System.out.println("Nenhum conteúdo assistido ainda.");
        } else {
            for (RegistroHistorico reg : historico) {
                System.out.println("[" + reg.getDataHoraFormatada() + "] " + 
                                   reg.getConteudo().getTitulo() + " - " + 
                                   reg.getMinutosAssistidos() + " min assistidos.");
            }
        }
        System.out.println("===============================\n");
    }

    // US08: Estatísticas e Hábitos
    public void exibirEstatisticas() {
        System.out.println("\n=== ESTATÍSTICAS DE USO ===");
        System.out.println("Mídias consumidas: " + totalMidiasConsumidas);
        System.out.println("Tempo total assistido: " + tempoTotalAssistido + " minutos");
        
        if (!estatisticasGenero.isEmpty()) {
            String generoFavorito = "";
            int maxTempo = -1;
            
            for (Map.Entry<String, Integer> entry : estatisticasGenero.entrySet()) {
                if (entry.getValue() > maxTempo) {
                    maxTempo = entry.getValue();
                    generoFavorito = entry.getKey();
                }
            }
            System.out.println("Género favorito: " + generoFavorito + " (" + maxTempo + " min)");
        }
        System.out.println("===========================\n");
    }
}
