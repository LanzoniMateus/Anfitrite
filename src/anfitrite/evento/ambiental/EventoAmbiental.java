package anfitrite.evento.ambiental;

import anfitrite.evento.Evento;

public class EventoAmbiental extends Evento {
    private double areaAfetadaKm2;

    public EventoAmbiental(String tipo, String descricao, int severidade, double areaAfetadaKm2) {
        super(tipo, descricao, severidade);
        this.areaAfetadaKm2 = areaAfetadaKm2;
    }

    @Override
    public double calcularImpactoIPO() {
        double impacto = 0;
        double fatorArea = 0;
        if (areaAfetadaKm2 <= 100) {
            fatorArea = 1.0;
        } else if (areaAfetadaKm2 <= 1000) {
            fatorArea = 1.5;
        } else {
            fatorArea = 2.0;
        }
        impacto = getSeveridade() * 4 * fatorArea;
        return impacto;
    }

    @Override
    public String getCategoria() {
        return "Ambiental";
    }

    @Override
    public String toString() {
        String aux = super.toString();
        aux += "Área afetada: " + String.format("%.1f", areaAfetadaKm2) + " km²\n";
        aux += "Impacto no IPO: -" + String.format("%.1f", calcularImpactoIPO()) + " pontos\n";
        return aux;
    }

    public double getAreaAfetadaKm2() {
        return areaAfetadaKm2;
    }

    public void setAreaAfetadaKm2(double areaAfetadaKm2) {
        this.areaAfetadaKm2 = areaAfetadaKm2;
    }
}
