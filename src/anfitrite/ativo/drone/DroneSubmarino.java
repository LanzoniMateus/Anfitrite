package anfitrite.ativo.drone;

import anfitrite.ativo.AtivoMonitoramento;
import anfitrite.interfaces.Comunicavel;
import anfitrite.interfaces.Recarregavel;

public class DroneSubmarino extends AtivoMonitoramento implements Comunicavel, Recarregavel {
    private double profundidadeMaxima;
    private double autonomiaHoras;
    private double velocidadeMaxNos;

    public DroneSubmarino(String id, String nome, double nivelBateria,
                          double profundidadeMaxima, double autonomiaHoras, double velocidadeMaxNos) {
        super(id, nome, nivelBateria);
        this.profundidadeMaxima = profundidadeMaxima;
        this.autonomiaHoras = autonomiaHoras;
        this.velocidadeMaxNos = velocidadeMaxNos;
    }

    @Override
    public double calcularEficiencia() {
        double eficiencia = 0;
        eficiencia = (getNivelBateria() / 100) * (autonomiaHoras * 5) + velocidadeMaxNos * 2;
        if (eficiencia > 100) {
            eficiencia = 100;
        }
        return eficiencia;
    }

    public double calcularAlcanceMissao() {
        double alcance = 0;
        double horasUteis = autonomiaHoras * (getNivelBateria() / 100);
        alcance = horasUteis * velocidadeMaxNos * 1.852;
        return alcance;
    }

    @Override
    public String descreverCalculoEspecifico() {
        return "Alcance de missão: " + String.format("%.1f", calcularAlcanceMissao()) + " km\n";
    }

    @Override
    public String enviarDados() {
        String aux = "";
        aux += "Drone " + getNome() + " transmitindo via sonar acústico\n";
        aux += "Profundidade máxima: " + profundidadeMaxima + " m\n";
        aux += "Força do sinal: " + getForcaSinal() + "%";
        return aux;
    }

    @Override
    public int getForcaSinal() {
        int forca = 0;
        if (profundidadeMaxima <= 200) {
            forca = 90;
        } else if (profundidadeMaxima <= 1000) {
            forca = 65;
        } else {
            forca = 40;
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
        double tempo = faltando / 25;
        return tempo;
    }

    @Override
    public String getTipo() {
        return "Drone Submarino";
    }

    @Override
    public String toString() {
        String aux = super.toString();
        aux += "Profundidade máxima: " + profundidadeMaxima + " m\n";
        aux += "Autonomia: " + autonomiaHoras + " h\n";
        aux += "Velocidade máx: " + velocidadeMaxNos + " nós\n";
        return aux;
    }

    public double getProfundidadeMaxima() {
        return profundidadeMaxima;
    }

    public void setProfundidadeMaxima(double profundidadeMaxima) {
        this.profundidadeMaxima = profundidadeMaxima;
    }

    public double getAutonomiaHoras() {
        return autonomiaHoras;
    }

    public void setAutonomiaHoras(double autonomiaHoras) {
        this.autonomiaHoras = autonomiaHoras;
    }

    public double getVelocidadeMaxNos() {
        return velocidadeMaxNos;
    }

    public void setVelocidadeMaxNos(double velocidadeMaxNos) {
        this.velocidadeMaxNos = velocidadeMaxNos;
    }
}
