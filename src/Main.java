import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO SISTEMA DE AUDITORIA SMT ===\n");

        // Lista para armazenar o histórico de testes da rodada
        List<Auditoria> historicoRodada = new ArrayList<>();

        // Simulando a checagem de múltiplos objetos na linha de produção
        historicoRodada.add(AuditoriaFactory.criarAuditoria("VISUAL", "PCB-XT901", true));
        historicoRodada.add(AuditoriaFactory.criarAuditoria("FUNCIONAL", "PCB-XT901", true));
        
        historicoRodada.add(AuditoriaFactory.criarAuditoria("VISUAL", "PCB-XT902", false)); // Falha visual encontrada
        historicoRodada.add(AuditoriaFactory.criarAuditoria("FUNCIONAL", "PCB-XT903", true));

        // Executando as auditorias na tela do terminal
        for (Auditoria aud : historicoRodada) {
            if (aud != null) {
                aud.realizarAuditoria();
                ((IAuditoravel) aud).gerarRelatorio();
                System.out.println("------------------------------------------");
            }
        }

        // GERANDO O DASHBOARD VISUAL
        DashboardGenerator.gerarDashboard(historicoRodada);

        System.out.println("\n=== PROCESSAMENTO FINALIZADO ===");
    }
}