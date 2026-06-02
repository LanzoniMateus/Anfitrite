package anfitrite.ativo;

public abstract class AtivoMonitoramento {
    private String id;
    private String nome;
    private double nivelBateria;
    private boolean operacional;

    public AtivoMonitoramento(String id, String nome, double nivelBateria) {
        this.id = id;
        this.nome = nome;
        this.nivelBateria = nivelBateria;
        this.operacional = true;
    }

    public abstract double calcularEficiencia();

    public abstract String getTipo();

    public abstract String descreverCalculoEspecifico();

    @Override
    public String toString() {
        String aux = "";
        aux += "Tipo: " + getTipo() + "\n";
        aux += "ID: " + id + "\n";
        aux += "Nome: " + nome + "\n";
        aux += "Bateria: " + String.format("%.1f", nivelBateria) + "%\n";
        aux += "Operacional: " + (operacional ? "Sim" : "Não") + "\n";
        return aux;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNivelBateria() {
        return nivelBateria;
    }

    public void setNivelBateria(double nivelBateria) {
        this.nivelBateria = nivelBateria;
    }

    public boolean isOperacional() {
        return operacional;
    }

    public void setOperacional(boolean operacional) {
        this.operacional = operacional;
    }
}
