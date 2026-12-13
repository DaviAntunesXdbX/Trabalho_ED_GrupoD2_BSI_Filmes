package modelos;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegistroHistorico {
    private Conteudo conteudo;
    private LocalDateTime dataHora;
    private int minutosAssistidos;

    public RegistroHistorico(Conteudo conteudo, int minutosAssistidos) {
        this.conteudo = conteudo;
        this.minutosAssistidos = minutosAssistidos;
        this.dataHora = LocalDateTime.now(); 
    }

    public Conteudo getConteudo() { return conteudo; }
    public int getMinutosAssistidos() { return minutosAssistidos; }
    
    public String getDataHoraFormatada() {
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataHora.format(formatador);
    }
}
