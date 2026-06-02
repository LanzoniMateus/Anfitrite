package anfitrite.ativo.satelite;

import anfitrite.ativo.AtivoMonitoramento;
import anfitrite.interfaces.Comunicavel;

public class SateliteOrbital extends AtivoMonitoramento implements Comunicavel {
    private double altitudeKm;
    private double areaCoberturaKm2;
    private int passagensDiarias;

    public SateliteOrbital(String id, String nome, double nivelBateria,
                           double altitudeKm, double areaCoberturaKm2, int passagensDiarias) {
        super(id, nome, nivelBateria);
        this.altitudeKm = altitudeKm;
        this.areaCoberturaKm2 = areaCoberturaKm2;
        this.passagensDiarias = passagensDiarias;
    }

    @Override
    public double calcularEficiencia() {
        double eficiencia = 0;
        eficiencia = (getNivelBateria() / 100) * passagensDiarias * 10;
        if (eficiencia > 100) {
            eficiencia = 100;
        }
        return eficiencia;
    }

    public double calcularCoberturaDiaria() {
        double cobertura = 0;
        cobertura = areaCoberturaKm2 * passagensDiarias;
        return cobertura;
    }

    @Override
    public String descreverCalculoEspecifico() {
        return "Cobertura diária: " + String.format("%.0f", calcularCoberturaDiaria()) + " km²\n";
    }

    @Override
    public String enviarDados() {
        String aux = "";
        aux += "Satélite " + getNome() + " transmitindo via banda Ka\n";
        aux += "Altitude: " + altitudeKm + " km\n";
        aux += "Força do sinal: " + getForcaSinal() + "%";
        return aux;
    }

    @Override
    public int getForcaSinal() {
        int forca = 0;
        if (altitudeKm <= 2000) {
            forca = 95;
        } else if (altitudeKm <= 20000) {
            forca = 75;
        } else {
            forca = 55;
        }
        return forca;
    }

    @Override
    public String getTipo() {
        return "Satélite Orbital";
    }

    @Override
    public String toString() {
        String aux = super.toString();
        aux += "Altitude: " + altitudeKm + " km\n";
        aux += "Área de cobertura: " + areaCoberturaKm2 + " km²\n";
        aux += "Passagens diárias: " + passagensDiarias + "\n";
        return aux;
    }

    public double getAltitudeKm() {
        return altitudeKm;
    }

    public void setAltitudeKm(double altitudeKm) {
        this.altitudeKm = altitudeKm;
    }

    public double getAreaCoberturaKm2() {
        return areaCoberturaKm2;
    }

    public void setAreaCoberturaKm2(double areaCoberturaKm2) {
        this.areaCoberturaKm2 = areaCoberturaKm2;
    }

    public int getPassagensDiarias() {
        return passagensDiarias;
    }

    public void setPassagensDiarias(int passagensDiarias) {
        this.passagensDiarias = passagensDiarias;
    }
}
