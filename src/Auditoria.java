public abstract class Auditoria {
    private String placaId;
    private boolean aprovada; // Novo atributo para o status

    public Auditoria(String placaId, boolean aprovada) {
        this.placaId = placaId;
        this.aprovada = aprovada;
    }

    public String getPlacaId() { return placaId; }
    public boolean isAprovada() { return aprovada; }
    
    // Método para retornar o nome do tipo de auditoria dinamicamente
    public String getTipo() {
        return this.getClass().getSimpleName().replace("Auditoria", "");
    }

    public abstract void realizarAuditoria();
}