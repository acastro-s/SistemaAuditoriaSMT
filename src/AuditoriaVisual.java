public class AuditoriaVisual extends Auditoria implements IAuditoravel {
    
    public AuditoriaVisual(String placaId, boolean aprovada) {
        super(placaId, aprovada); 
    }

    @Override
    public void realizarAuditoria() {
        System.out.println("[VISUAL] Verificando solda SMT da placa: " + getPlacaId());
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("-> Relatório Visual gerado. Status: " + (isAprovada() ? "APROVADO" : "REPROVADO"));
    }
}