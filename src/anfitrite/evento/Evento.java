package anfitrite.evento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Evento {
    private String tipo;
    private String descricao;
    private int severidade;
    private LocalDateTime dataHora;

    public Evento(String tipo, String descricao, int severidade) {
        this.tipo = tipo;
        this.descricao = descricao;
        this.severidade = severidade;
        this.dataHora = LocalDateTime.now();
    }

    public abstract double calcularImpactoIPO();

    public abstract String getCategoria();

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String aux = "";
        aux += "Categoria: " + getCategoria() + "\n";
        aux += "Tipo: " + tipo + "\n";
        aux += "Descrição: " + descricao + "\n";
        aux += "Severidade: " + severidade + "/5\n";
        aux += "Data/hora: " + dataHora.format(formato) + "\n";
        return aux;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getSeveridade() {
        return severidade;
    }

    public void setSeveridade(int severidade) {
        this.severidade = severidade;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
}
