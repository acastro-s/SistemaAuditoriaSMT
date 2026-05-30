public class AuditoriaFactory {
    
    public static Auditoria criarAuditoria(String tipo, String placaId, boolean aprovada) {
        if (tipo.equalsIgnoreCase("VISUAL")) {
            return new AuditoriaVisual(placaId, aprovada);
        } else if (tipo.equalsIgnoreCase("FUNCIONAL")) {
            return new AuditoriaFuncional(placaId, aprovada);
        }
        return null;
    }
}