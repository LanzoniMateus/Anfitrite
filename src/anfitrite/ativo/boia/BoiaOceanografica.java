package anfitrite.ativo.boia;

import anfitrite.ativo.AtivoMonitoramento;
import anfitrite.interfaces.Comunicavel;
import anfitrite.interfaces.Recarregavel;

public class BoiaOceanografica extends AtivoMonitoramento implements Comunicavel, Recarregavel {
    private double profundidadeSensor;
    private double temperaturaAgua;
    private double salinidade;

    public BoiaOceanografica(String id, String nome, double nivelBateria,
                             double profundidadeSensor, double temperaturaAgua, double salinidade) {
        super(id, nome, nivelBateria);
        this.profundidadeSensor = profundidadeSensor;
        this.temperaturaAgua = temperaturaAgua;
        this.salinidade = salinidade;
    }

    @Override
    public double calcularEficiencia() {
        double eficiencia = 0;
        eficiencia = getNivelBateria() * 0.6 + (100 - Math.abs(salinidade - 35) * 5) * 0.4;
        if (eficiencia < 0) {
            eficiencia = 0;
        }
        if (eficiencia > 100) {
            eficiencia = 100;
        }
        return eficiencia;
    }

    public double calcularIndiceQualidadeAgua() {
        double indice = 0;
        double fatorTemp = 0;
        double fatorSalinidade = 0;

        if (temperaturaAgua >= 18 && temperaturaAgua <= 28) {
            fatorTemp = 50;
        } else if (temperaturaAgua >= 10 && temperaturaAgua < 18) {
            fatorTemp = 35;
        } else {
            fatorTemp = 15;
        }

        if (salinidade >= 33 && salinidade <= 37) {
            fatorSalinidade = 50;
        } else if (salinidade >= 30 && salinidade < 33) {
            fatorSalinidade = 30;
        } else {
            fatorSalinidade = 15;
        }

        indice = fatorTemp + fatorSalinidade;
        return indice;
    }

    @Override
    public String descreverCalculoEspecifico() {
        return "Índice de qualidade da água: " + String.format("%.1f", calcularIndiceQualidadeAgua()) + " / 100\n";
    }

    @Override
    public String enviarDados() {
        String aux = "";
        aux += "Boia " + getNome() + " transmitindo via rádio marítimo\n";
        aux += "Temperatura: " + temperaturaAgua + "°C\n";
        aux += "Salinidade: " + salinidade + " PSU\n";
        aux += "Força do sinal: " + getForcaSinal() + "%";
        return aux;
    }

    @Override
    public int getForcaSinal() {
        int forca = 0;
        if (getNivelBateria() >= 50) {
            forca = 85;
        } else if (getNivelBateria() >= 20) {
            forca = 60;
        } else {
            forca = 30;
        }
        return forca;
    }

    @Override
    public void recarregar(double porcentagem) {
        double nova = getNivelBateria() + porcentagem;
        if (nova > 100) {
            nova = 100;
        }
        setNivelBateria(nova);
    }

    @Override
    public double estimarTempoRecarga() {
        double faltando = 100 - getNivelBateria();
        double tempo = faltando / 8;
        return tempo;
    }

    @Override
    public String getTipo() {
        return "Boia Oceanográfica";
    }

    @Override
    public String toString() {
        String aux = super.toString();
        aux += "Profundidade do sensor: " + profundidadeSensor + " m\n";
        aux += "Temperatura da água: " + temperaturaAgua + " °C\n";
        aux += "Salinidade: " + salinidade + " PSU\n";
        return aux;
    }

    public double getProfundidadeSensor() {
        return profundidadeSensor;
    }

    public void setProfundidadeSensor(double profundidadeSensor) {
        this.profundidadeSensor = profundidadeSensor;
    }

    public double getTemperaturaAgua() {
        return temperaturaAgua;
    }

    public void setTemperaturaAgua(double temperaturaAgua) {
        this.temperaturaAgua = temperaturaAgua;
    }

    public double getSalinidade() {
        return salinidade;
    }

    public void setSalinidade(double salinidade) {
        this.salinidade = salinidade;
    }
}
