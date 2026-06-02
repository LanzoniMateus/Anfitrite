package anfitrite.sistema;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import anfitrite.ativo.AtivoMonitoramento;
import anfitrite.evento.Evento;
import anfitrite.regiao.RegiaoOceanica;

public class SistemaAnfitrite {
    private ArrayList<AtivoMonitoramento> ativos;
    private ArrayList<RegiaoOceanica> regioes;
    private ArrayList<Evento> eventos;

    public SistemaAnfitrite() {
        this.ativos = new ArrayList<>();
        this.regioes = new ArrayList<>();
        this.eventos = new ArrayList<>();
    }

    public void adicionarAtivo(AtivoMonitoramento a) {
        ativos.add(a);
    }

    public void adicionarRegiao(RegiaoOceanica r) {
        regioes.add(r);
    }

    public void adicionarEvento(Evento e) {
        eventos.add(e);
    }

    public List<AtivoMonitoramento> getAtivos() {
        return Collections.unmodifiableList(ativos);
    }

    public List<RegiaoOceanica> getRegioes() {
        return Collections.unmodifiableList(regioes);
    }

    public List<Evento> getEventos() {
        return Collections.unmodifiableList(eventos);
    }

    public double calcularSaudeFrota() {
        if (ativos.isEmpty()) {
            return 0;
        }
        double somaBateria = 0;
        int operacionais = 0;
        for (AtivoMonitoramento a : ativos) {
            somaBateria += a.getNivelBateria();
            if (a.isOperacional()) {
                operacionais++;
            }
        }
        double mediaBateria = somaBateria / ativos.size();
        double proporcaoOperacional = ((double) operacionais / ativos.size()) * 100;
        double saude = (mediaBateria * 0.5) + (proporcaoOperacional * 0.5);
        return saude;
    }

    public double calcularCoberturaRegioes() {
        if (regioes.isEmpty()) {
            return 0;
        }
        int monitoradas = 0;
        for (RegiaoOceanica r : regioes) {
            if (r.isMonitorada()) {
                monitoradas++;
            }
        }
        double cobertura = ((double) monitoradas / regioes.size()) * 100;
        return cobertura;
    }

    public double calcularPressaoEventos() {
        if (eventos.isEmpty()) {
            return 100;
        }
        double impactoTotal = 0;
        for (Evento e : eventos) {
            impactoTotal += e.calcularImpactoIPO();
        }
        double pressao = 100 - impactoTotal;
        if (pressao < 0) {
            pressao = 0;
        }
        return pressao;
    }

    public double calcularIPO() {
        double saude = calcularSaudeFrota();
        double cobertura = calcularCoberturaRegioes();
        double pressao = calcularPressaoEventos();
        double ipo = (saude * 0.40) + (cobertura * 0.35) + (pressao * 0.25);
        return ipo;
    }

    public String classificarIPO(double ipo) {
        String classificacao = "";
        if (ipo >= 75) {
            classificacao = "VERDE - Operação plena";
        } else if (ipo >= 40) {
            classificacao = "AMARELO - Operação parcial";
        } else {
            classificacao = "VERMELHO - Crise operacional";
        }
        return classificacao;
    }

    public String gerarRelatorioIPO() {
        double saude = calcularSaudeFrota();
        double cobertura = calcularCoberturaRegioes();
        double pressao = calcularPressaoEventos();
        double ipo = calcularIPO();

        String aux = "";
        aux += "===== ÍNDICE DE PRONTIDÃO OPERACIONAL =====\n\n";
        aux += "Saúde da Frota (40%): " + String.format("%.1f", saude) + "\n";
        aux += "Cobertura de Regiões (35%): " + String.format("%.1f", cobertura) + "\n";
        aux += "Pressão de Eventos (25%): " + String.format("%.1f", pressao) + "\n\n";
        aux += "IPO TOTAL: " + String.format("%.1f", ipo) + " / 100\n";
        aux += "Status: " + classificarIPO(ipo) + "\n";
        return aux;
    }

    public String gerarRelatorioGeral() {
        String aux = "";
        aux += "===== RELATÓRIO GERAL DO SISTEMA =====\n\n";
        aux += "Total de ativos: " + ativos.size() + "\n";
        aux += "Total de regiões: " + regioes.size() + "\n";
        aux += "Total de eventos registrados: " + eventos.size() + "\n\n";

        aux += "--- ATIVOS ---\n";
        if (ativos.isEmpty()) {
            aux += "Nenhum ativo cadastrado.\n";
        } else {
            for (AtivoMonitoramento a : ativos) {
                aux += a.toString();
                aux += "Eficiência: " + String.format("%.1f", a.calcularEficiencia()) + "\n";
                aux += "---\n";
            }
        }

        aux += "\n--- REGIÕES ---\n";
        if (regioes.isEmpty()) {
            aux += "Nenhuma região cadastrada.\n";
        } else {
            for (RegiaoOceanica r : regioes) {
                aux += r.toString();
                aux += "---\n";
            }
        }

        aux += "\n" + gerarRelatorioIPO();
        return aux;
    }
}
