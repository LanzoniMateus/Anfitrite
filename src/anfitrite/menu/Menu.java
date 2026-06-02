package anfitrite.menu;

import anfitrite.ativo.AtivoMonitoramento;
import anfitrite.ativo.boia.BoiaOceanografica;
import anfitrite.ativo.drone.DroneSubmarino;
import anfitrite.ativo.satelite.SateliteOrbital;
import anfitrite.evento.Evento;
import anfitrite.evento.ambiental.EventoAmbiental;
import anfitrite.evento.operacional.EventoOperacional;
import anfitrite.interfaces.Comunicavel;
import anfitrite.interfaces.Recarregavel;
import anfitrite.regiao.RegiaoOceanica;
import anfitrite.sistema.SistemaAnfitrite;
import anfitrite.util.Util;

public class Menu {
    private SistemaAnfitrite sistema;

    public Menu(SistemaAnfitrite sistema) {
        this.sistema = sistema;
    }

    public void iniciar() {
        String[] opcoesMenu = {
                "Cadastrar nova entidade",
                "Listar ativos",
                "Listar regiões",
                "Executar cálculo específico de um ativo",
                "Registrar evento",
                "Consultar histórico de eventos",
                "Recarregar um ativo",
                "Alterar status operacional de um ativo",
                "Calcular e exibir IPO",
                "Exibir relatório geral",
                "Carregar dados de demonstração",
                "Sair"
        };

        boolean executando = true;
        while (executando) {
            int opcao = Util.exibirMenuVertical("===== ANFITRITE =====\nSelecione uma opção:", opcoesMenu);

            if (opcao == -1 || opcao == 11) {
                executando = false;
                Util.exibirMensagem("Encerrando Anfitrite. Até logo!");
            } else if (opcao == 0) {
                cadastrarEntidade();
            } else if (opcao == 1) {
                listarAtivos();
            } else if (opcao == 2) {
                listarRegioes();
            } else if (opcao == 3) {
                executarCalculoEspecifico();
            } else if (opcao == 4) {
                registrarEvento();
            } else if (opcao == 5) {
                consultarHistoricoEventos();
            } else if (opcao == 6) {
                recarregarAtivo();
            } else if (opcao == 7) {
                alterarStatusOperacional();
            } else if (opcao == 8) {
                Util.exibirMensagemLonga(sistema.gerarRelatorioIPO());
            } else if (opcao == 9) {
                Util.exibirMensagemLonga(sistema.gerarRelatorioGeral());
            } else if (opcao == 10) {
                carregarDadosDemonstracao();
            }
        }
    }

    public void carregarDadosDemonstracao() {
        if (!sistema.getAtivos().isEmpty() || !sistema.getRegioes().isEmpty()) {
            String[] opcoes = {"Sim", "Não"};
            int confirma = Util.exibirMenu("Já existem dados cadastrados.\n"
                    + "Carregar dados de demonstração adicionará novos itens à lista.\nDeseja continuar?", opcoes);
            if (confirma != 0) {
                return;
            }
        }

        sistema.adicionarAtivo(new SateliteOrbital("SAT-01", "Poseidon-1", 95.0, 800, 50000, 14));
        sistema.adicionarAtivo(new BoiaOceanografica("BOI-01", "Triton-Sul", 70.0, 50, 24.5, 35.2));
        sistema.adicionarAtivo(new DroneSubmarino("DRN-01", "Nautilus-X", 60.0, 600, 8, 5));

        RegiaoOceanica r1 = new RegiaoOceanica("Atlântico Sul", -20.5, -35.0, 3);
        r1.setMonitorada(true);
        sistema.adicionarRegiao(r1);

        RegiaoOceanica r2 = new RegiaoOceanica("Fossa de Marianas", 11.3, 142.2, 2);
        sistema.adicionarRegiao(r2);

        sistema.adicionarEvento(new EventoAmbiental("Vazamento", "Vazamento de petróleo detectado", 3, 250));
        sistema.adicionarEvento(new EventoOperacional("Falha de equipamento", "Sensor de salinidade da boia BOI-01 instável", 2, "BOI-01"));

        Util.exibirMensagem("Dados de demonstração carregados!\n\n"
                + "Foram adicionados:\n"
                + "- 3 ativos (1 satélite, 1 boia, 1 drone)\n"
                + "- 2 regiões oceânicas\n"
                + "- 2 eventos (1 ambiental, 1 operacional)\n\n"
                + "Use o menu para registrar eventos e calcular o IPO.");
    }

    public void cadastrarEntidade() {
        String[] tiposEntidade = {"Ativo de monitoramento", "Região oceânica", "Cancelar"};
        int escolha = Util.exibirMenu("O que deseja cadastrar?", tiposEntidade);

        if (escolha == -1 || escolha == 2) {
            return;
        }

        if (escolha == 0) {
            cadastrarAtivo();
        } else if (escolha == 1) {
            cadastrarRegiao();
        }
    }

    public void cadastrarAtivo() {
        String[] tipos = {"Satélite Orbital", "Boia Oceanográfica", "Drone Submarino", "Cancelar"};
        int tipo = Util.exibirMenu("Tipo de ativo:", tipos);

        if (tipo == -1 || tipo == 3) {
            return;
        }

        String id = Util.lerTextoObrigatorio("ID do ativo:");
        String nome = Util.lerTextoObrigatorio("Nome do ativo:");
        double bateria = Util.lerDoubleFaixa("Nível de bateria:", 0, 100);

        if (tipo == 0) {
            double altitude = Util.lerDoubleFaixa("Altitude orbital (km):", 200, 40000);
            double area = Util.lerDoubleFaixa("Área de cobertura (km²):", 1, 1000000);
            int passagens = Util.lerIntFaixa("Passagens diárias:", 1, 100);
            sistema.adicionarAtivo(new SateliteOrbital(id, nome, bateria, altitude, area, passagens));
        } else if (tipo == 1) {
            double prof = Util.lerDoubleFaixa("Profundidade do sensor (m):", 0, 11000);
            double temp = Util.lerDoubleFaixa("Temperatura da água (°C):", -2, 40);
            double sal = Util.lerDoubleFaixa("Salinidade (PSU):", 0, 50);
            sistema.adicionarAtivo(new BoiaOceanografica(id, nome, bateria, prof, temp, sal));
        } else if (tipo == 2) {
            double profMax = Util.lerDoubleFaixa("Profundidade máxima (m):", 0, 11000);
            double autonomia = Util.lerDoubleFaixa("Autonomia (horas):", 0.1, 200);
            double velocidade = Util.lerDoubleFaixa("Velocidade máxima (nós):", 0.1, 50);
            sistema.adicionarAtivo(new DroneSubmarino(id, nome, bateria, profMax, autonomia, velocidade));
        }

        Util.exibirMensagem("Ativo cadastrado com sucesso!");
    }

    public void cadastrarRegiao() {
        String nome = Util.lerTextoObrigatorio("Nome da região:");
        double lat = Util.lerDoubleFaixa("Latitude:", -90, 90);
        double lon = Util.lerDoubleFaixa("Longitude:", -180, 180);
        int risco = Util.lerIntFaixa("Nível de risco ambiental:", 1, 5);

        RegiaoOceanica r = new RegiaoOceanica(nome, lat, lon, risco);

        String[] opcoes = {"Sim", "Não"};
        int monitorada = Util.exibirMenu("Esta região está sendo monitorada?", opcoes);
        if (monitorada == 0) {
            r.setMonitorada(true);
        }

        sistema.adicionarRegiao(r);
        Util.exibirMensagem("Região cadastrada com sucesso!");
    }

    public void listarAtivos() {
        if (sistema.getAtivos().isEmpty()) {
            Util.exibirMensagem("Nenhum ativo cadastrado.");
            return;
        }
        String aux = "===== ATIVOS CADASTRADOS =====\n\n";
        for (AtivoMonitoramento a : sistema.getAtivos()) {
            aux += a.toString();
            aux += "---\n";
        }
        Util.exibirMensagemLonga(aux);
    }

    public void listarRegioes() {
        if (sistema.getRegioes().isEmpty()) {
            Util.exibirMensagem("Nenhuma região cadastrada.");
            return;
        }
        String aux = "===== REGIÕES CADASTRADAS =====\n\n";
        for (RegiaoOceanica r : sistema.getRegioes()) {
            aux += r.toString();
            aux += "---\n";
        }
        Util.exibirMensagemLonga(aux);
    }

    public void executarCalculoEspecifico() {
        if (sistema.getAtivos().isEmpty()) {
            Util.exibirMensagem("Nenhum ativo cadastrado.");
            return;
        }

        String lista = "Ativos disponíveis:\n";
        for (int i = 0; i < sistema.getAtivos().size(); i++) {
            AtivoMonitoramento a = sistema.getAtivos().get(i);
            lista += i + " - " + a.getTipo() + " | " + a.getNome() + "\n";
        }
        int indice = Util.lerIntFaixa(lista + "\nDigite o índice do ativo:", 0, sistema.getAtivos().size() - 1);

        AtivoMonitoramento a = sistema.getAtivos().get(indice);
        String aux = "";
        aux += "===== CÁLCULO ESPECÍFICO =====\n\n";
        aux += a.toString() + "\n";
        aux += "Eficiência geral: " + String.format("%.1f", a.calcularEficiencia()) + "\n";

        aux += a.descreverCalculoEspecifico();

        if (a instanceof Comunicavel) {
            aux += "\n--- Status de comunicação ---\n";
            aux += ((Comunicavel) a).enviarDados() + "\n";
        }

        Util.exibirMensagemLonga(aux);
    }

    public void registrarEvento() {
        String[] categorias = {"Ambiental (afeta o oceano)", "Operacional (afeta a frota)", "Cancelar"};
        int categoria = Util.exibirMenu("Categoria do evento:", categorias);

        if (categoria == -1 || categoria == 2) {
            return;
        }

        if (categoria == 0) {
            String[] tiposAmbientais = {"Vazamento", "Tempestade", "Bloom de algas"};
            int tipo = Util.exibirMenu("Tipo de evento ambiental:", tiposAmbientais);
            if (tipo == -1) {
                return;
            }
            String descricao = Util.lerTextoObrigatorio("Descrição do evento:");
            int severidade = Util.lerIntFaixa("Severidade do evento:", 1, 5);
            double area = Util.lerDoubleFaixa("Área afetada (km²):", 0.1, 100000);
            sistema.adicionarEvento(new EventoAmbiental(tiposAmbientais[tipo], descricao, severidade, area));
        } else {
            String[] tiposOperacionais = {"Falha de equipamento", "Perda de comunicação", "Bateria crítica"};
            int tipo = Util.exibirMenu("Tipo de evento operacional:", tiposOperacionais);
            if (tipo == -1) {
                return;
            }
            String descricao = Util.lerTextoObrigatorio("Descrição do evento:");
            int severidade = Util.lerIntFaixa("Severidade do evento:", 1, 5);

            String idAtivo;
            if (sistema.getAtivos().isEmpty()) {
                Util.exibirMensagem("Nenhum ativo cadastrado.\n"
                        + "O ativo afetado será informado como texto livre.");
                idAtivo = Util.lerTextoObrigatorio("ID do ativo afetado:");
            } else {
                String lista = "Ativos disponíveis:\n";
                for (int i = 0; i < sistema.getAtivos().size(); i++) {
                    AtivoMonitoramento a = sistema.getAtivos().get(i);
                    lista += i + " - " + a.getId() + " | " + a.getNome() + " (" + a.getTipo() + ")\n";
                }
                int indice = Util.lerIntFaixa(lista + "\nDigite o índice do ativo afetado:", 0, sistema.getAtivos().size() - 1);
                idAtivo = sistema.getAtivos().get(indice).getId();
            }

            sistema.adicionarEvento(new EventoOperacional(tiposOperacionais[tipo], descricao, severidade, idAtivo));
        }

        Util.exibirMensagem("Evento registrado com sucesso!\nO IPO será recalculado considerando este evento.");
    }

    public void consultarHistoricoEventos() {
        if (sistema.getEventos().isEmpty()) {
            Util.exibirMensagem("Nenhum evento registrado.");
            return;
        }
        String aux = "===== HISTÓRICO DE EVENTOS =====\n\n";
        for (Evento e : sistema.getEventos()) {
            aux += e.toString();
            aux += "---\n";
        }
        Util.exibirMensagemLonga(aux);
    }

    public void recarregarAtivo() {
        if (sistema.getAtivos().isEmpty()) {
            Util.exibirMensagem("Nenhum ativo cadastrado.");
            return;
        }

        String lista = "Ativos recarregáveis:\n";
        boolean temRecarregavel = false;
        for (int i = 0; i < sistema.getAtivos().size(); i++) {
            AtivoMonitoramento a = sistema.getAtivos().get(i);
            if (a instanceof Recarregavel) {
                lista += i + " - " + a.getTipo() + " | " + a.getNome() + " (bateria: "
                        + String.format("%.1f", a.getNivelBateria()) + "%)\n";
                temRecarregavel = true;
            }
        }

        if (!temRecarregavel) {
            Util.exibirMensagem("Nenhum ativo recarregável disponível.\n"
                    + "Satélites orbitais possuem fonte de energia permanente e não podem ser recarregados.");
            return;
        }

        int indice = Util.lerIntFaixa(lista + "\nDigite o índice do ativo:", 0, sistema.getAtivos().size() - 1);

        AtivoMonitoramento a = sistema.getAtivos().get(indice);
        if (!(a instanceof Recarregavel)) {
            Util.exibirErro("Este ativo não é recarregável.\nEscolha um ativo da lista acima.");
            return;
        }

        double porcentagem = Util.lerDoubleFaixa("Porcentagem a recarregar:", 0.1, 100);
        Recarregavel r = (Recarregavel) a;
        r.recarregar(porcentagem);

        String aux = "";
        aux += "Recarga aplicada!\n";
        aux += "Bateria atual: " + String.format("%.1f", a.getNivelBateria()) + "%\n";
        aux += "Tempo estimado para recarga completa: " + String.format("%.2f", r.estimarTempoRecarga()) + " h\n";
        Util.exibirMensagem(aux);
    }

    public void alterarStatusOperacional() {
        if (sistema.getAtivos().isEmpty()) {
            Util.exibirMensagem("Nenhum ativo cadastrado.");
            return;
        }

        String lista = "Ativos cadastrados:\n";
        for (int i = 0; i < sistema.getAtivos().size(); i++) {
            AtivoMonitoramento a = sistema.getAtivos().get(i);
            lista += i + " - " + a.getNome() + " | " + a.getTipo()
                    + " (Operacional: " + (a.isOperacional() ? "Sim" : "Não") + ")\n";
        }
        int indice = Util.lerIntFaixa(lista + "\nDigite o índice do ativo:", 0, sistema.getAtivos().size() - 1);

        AtivoMonitoramento a = sistema.getAtivos().get(indice);

        String[] opcoes = {"Operacional", "Fora de operação"};
        int novoStatus = Util.exibirMenu("Novo status para " + a.getNome() + ":", opcoes);
        if (novoStatus == -1) {
            return;
        }

        a.setOperacional(novoStatus == 0);

        Util.exibirMensagem("Status atualizado!\n"
                + a.getNome() + " agora está "
                + (a.isOperacional() ? "Operacional." : "Fora de operação."));
    }
}
