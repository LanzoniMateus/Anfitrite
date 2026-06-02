package anfitrite.evento.operacional;

import anfitrite.evento.Evento;

public class EventoOperacional extends Evento {
    private String ativoAfetadoId;

    public EventoOperacional(String tipo, String descricao, int severidade, String ativoAfetadoId) {
        super(tipo, descricao, severidade);
        this.ativoAfetadoId = ativoAfetadoId;
    }

    @Override
    public double calcularImpactoIPO() {
        double impacto = 0;
        impacto = getSeveridade() * 5;
        if (ativoAfetadoId != null && !ativoAfetadoId.isEmpty()) {
            impacto += 3;
        }
        return impacto;
    }

    @Override
    public String getCategoria() {
        return "Operacional";
    }

    @Override
    public String toString() {
        String aux = super.toString();
        aux += "Ativo afetado: " + (ativoAfetadoId.isEmpty() ? "Não especificado" : ativoAfetadoId) + "\n";
        aux += "Impacto no IPO: -" + String.format("%.1f", calcularImpactoIPO()) + " pontos\n";
        return aux;
    }

    public String getAtivoAfetadoId() {
        return ativoAfetadoId;
    }

    public void setAtivoAfetadoId(String ativoAfetadoId) {
        this.ativoAfetadoId = ativoAfetadoId;
    }
}
