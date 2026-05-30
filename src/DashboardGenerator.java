import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class DashboardGenerator {

    public static void gerarDashboard(List<Auditoria> auditorias) {
        String caminhoArquivo = "dashboard_qualidade.html";

        // O FileWriter sem o argumento 'true' vai sempre sobrescrever o arquivo de forma limpa
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            
            writer.write("<!DOCTYPE html>\n<html lang='pt-BR'>\n<head>\n");
            writer.write("<meta charset='UTF-8'>\n<title>Dashboard de Qualidade SMT</title>\n");
            writer.write("<style>\n");
            writer.write("body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f6f9; }\n");
            writer.write("h1 { color: #333; }\n");
            writer.write("table { width: 100%; border-collapse: collapse; margin-top: 20px; background: white; }\n");
            writer.write("th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }\n");
            writer.write("th { background-color: #0056b3; color: white; }\n");
            writer.write(".aprovado { color: #2e7d32; font-weight: bold; background-color: #e8f5e9; padding: 5px 10px; border-radius: 4px; }\n");
            writer.write(".reprovado { color: #c62828; font-weight: bold; background-color: #ffebee; padding: 5px 10px; border-radius: 4px; }\n");
            writer.write("</style>\n</head>\n<body>\n");
            
            writer.write("<h1>📋 Painel de Controle de Qualidade - Linha SMT</h1>\n");
            writer.write("<p>Relatório gerado automaticamente pelo sistema de Auditoria.</p>\n");
            
            writer.write("<table>\n<tr><th>ID da Placa</th><th>Tipo de Inspeção</th><th>Status do Teste</th></tr>\n");

            // Loop para criar as linhas da tabela dinamicamente com os dados do sistema
            for (Auditoria aud : auditorias) {
                String statusClasse = aud.isAprovada() ? "aprovado" : "reprovado";
                String statusTexto = aud.isAprovada() ? "APROVADO" : "REPROVADO";
                
                writer.write("<tr>\n");
                writer.write("  <td>" + aud.getPlacaId() + "</td>\n");
                writer.write("  <td>" + aud.getTipo() + "</td>\n");
                writer.write("  <td><span class='" + statusClasse + "'>" + statusTexto + "</span></td>\n");
                writer.write("</tr>\n");
            }

            writer.write("</table>\n</body>\n</html>");
            
            System.out.println("\n🌐 [DASHBOARD] Arquivo 'dashboard_qualidade.html' gerado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao gerar o dashboard: " + e.getMessage());
        }
    }
}