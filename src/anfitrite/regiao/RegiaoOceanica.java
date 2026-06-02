package anfitrite.regiao;

import anfitrite.interfaces.Comunicavel;

public class RegiaoOceanica implements Comunicavel {
    private String nome;
    private double latitude;
    private double longitude;
    private int nivelRiscoAmbiental;
    private boolean monitorada;

    public RegiaoOceanica(String nome, double latitude, double longitude, int nivelRiscoAmbiental) {
        this.nome = nome;
        this.latitude = latitude;
        this.longitude = longitude;
        this.nivelRiscoAmbiental = nivelRiscoAmbiental;
        this.monitorada = false;
    }

    @Override
    public String enviarDados() {
        String aux = "";
        aux += "Boletim da região " + nome + "\n";
        aux += "Coordenadas: (" + latitude + ", " + longitude + ")\n";
        aux += "Status: " + (monitorada ? "Sob monitoramento ativo" : "Sem monitoramento") + "\n";
        aux += "Risco ambiental: " + nivelRiscoAmbiental + "/5";
        return aux;
    }

    @Override
    public int getForcaSinal() {
        int forca = 0;
        if (monitorada) {
            forca = 100 - (nivelRiscoAmbiental * 10);
        } else {
            forca = 0;
        }
        return forca;
    }

    @Override
    public String toString() {
        String aux = "";
        aux += "Região: " + nome + "\n";
        aux += "Coordenadas: (" + latitude + ", " + longitude + ")\n";
        aux += "Nível de risco ambiental: " + nivelRiscoAmbiental + "/5\n";
        aux += "Monitorada: " + (monitorada ? "Sim" : "Não") + "\n";
        return aux;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public int getNivelRiscoAmbiental() {
        return nivelRiscoAmbiental;
    }

    public void setNivelRiscoAmbiental(int nivelRiscoAmbiental) {
        this.nivelRiscoAmbiental = nivelRiscoAmbiental;
    }

    public boolean isMonitorada() {
        return monitorada;
    }

    public void setMonitorada(boolean monitorada) {
        this.monitorada = monitorada;
    }
}
