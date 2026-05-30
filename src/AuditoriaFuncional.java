public class AuditoriaFuncional extends Auditoria implements IAuditoravel {
    
    public AuditoriaFuncional(String placaId, boolean aprovada) {
        super(placaId, aprovada);
    }

    @Override
    public void realizarAuditoria() {
        System.out.println("[FUNCIONAL] Testando sinais elétricos da placa: " + getPlacaId());
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("-> Relatório Funcional gerado. Status: " + (isAprovada() ? "APROVADO" : "REPROVADO"));
    }
}