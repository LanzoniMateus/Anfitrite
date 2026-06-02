# Diário de Decisões — Projeto Anfitrite

## 1. Tema escolhido

**Anfitrite** — Sistema de monitoramento oceânico baseado em uma rede heterogênea de ativos: satélites orbitais, boias oceanográficas e drones submarinos. O sistema acompanha o estado da frota, as regiões oceânicas sob vigilância e os eventos críticos (vazamentos, tempestades, blooms de algas, pesca ilegal, falhas), conectando-se à nova economia espacial pelo uso de satélites de observação da Terra para apoiar decisões ambientais e estratégicas.

## 2. Descrição e justificativa das classes

- **`AtivoMonitoramento`** (classe base abstrata): centraliza o que é comum a todo equipamento da rede — `id`, `nome`, `nivelBateria`, `operacional`. Modelada como abstrata porque "ativo de monitoramento" não existe como entidade concreta no mundo real — só existem satélites, boias e drones. O método `calcularEficiencia()` é abstrato porque cada tipo calcula eficiência de forma diferente, forçando especialização nas filhas (polimorfismo). Atributos privados com getters/setters garantem encapsulamento (RF02). Declara também o método abstrato `descreverCalculoEspecifico()`: cada filha possui um cálculo próprio (cobertura diária, índice de qualidade da água, alcance de missão) e este método obriga cada uma a formatar e descrever o seu próprio resultado. Foi adicionado para eliminar uma cadeia `instanceof` + cast que existia no `Menu` — agora o `Menu` nunca precisa saber o tipo concreto do ativo: invoca `a.descreverCalculoEspecifico()` e cada classe responde com o seu cálculo. É polimorfismo puro: a decisão de "qual cálculo mostrar" mora na classe que detém os dados, não centralizada na interface.

- **`SateliteOrbital`** (filha): especializa o ativo com `altitudeKm`, `areaCoberturaKm2` e `passagensDiarias`. Sobrescreve `calcularEficiencia()` ponderando bateria e passagens, e adiciona o método próprio `calcularCoberturaDiaria()` — específico do papel orbital, que não faria sentido em boia ou drone. Implementa `Comunicavel` (transmite via banda Ka) mas **não** `Recarregavel`, pois satélites têm fonte de energia permanente.

- **`BoiaOceanografica`** (filha): especializa com `profundidadeSensor`, `temperaturaAgua` e `salinidade`. Cálculo próprio `calcularIndiceQualidadeAgua()`, combinando faixas ideais de temperatura e salinidade — lógica que só faz sentido na boia. Implementa as duas interfaces (recarga solar).

- **`DroneSubmarino`** (filha): especializa com `profundidadeMaxima`, `autonomiaHoras` e `velocidadeMaxNos`. Cálculo próprio `calcularAlcanceMissao()` (autonomia × velocidade × bateria). Implementa as duas interfaces (recarga via docking).

- **`RegiaoOceanica`**: entidade de domínio que representa uma área oceânica monitorada (coordenadas, nível de risco, status de monitoramento). É uma classe independente, **não pertence à hierarquia de `AtivoMonitoramento`** — uma região não é um instrumento, é o objeto da observação. Implementa `Comunicavel` porque a região também emite "boletins" de status — o que demonstra o uso de interface atravessando hierarquias diferentes.

- **`Evento`** (classe base abstrata) — segunda hierarquia de herança do projeto. Centraliza o que é comum a qualquer ocorrência (tipo, descrição, severidade, data/hora) e declara `calcularImpactoIPO()` como abstrato, pois o impacto varia conforme a natureza do evento. Modelada como abstrata porque "evento" no domínio sempre tem categoria — não existe evento "genérico".

- **`EventoAmbiental`** (filha) — eventos que afetam o oceano: vazamento, tempestade, bloom de algas. Atributo próprio `areaAfetadaKm2`. O impacto no IPO cresce não-linearmente com a área (fator 1.0, 1.5 ou 2.0) — porque um vazamento de 100 km² é muito mais grave que dois de 50 km².

- **`EventoOperacional`** (filha) — eventos que afetam a frota: falha de equipamento, perda de comunicação, bateria crítica. Atributo próprio `ativoAfetadoId`. O impacto considera um agravante quando há um ativo específico identificado (mais 3 pontos), pois isso significa que sabemos exatamente o que perdeu capacidade — diferente de uma falha difusa.

- **`SistemaAnfitrite`**: agregadora central. Mantém os três `ArrayList` (ativos, regiões, eventos — RF05) e concentra a lógica do **IPO**, iterando polimorficamente sobre os ativos. Separada do Main para isolar regra de negócio.

- **`Util`**: encapsula toda interação com `JOptionPane` (RF01). Métodos estáticos para leitura validada (`lerIntFaixa`, `lerDoubleFaixa`, `lerTextoObrigatorio`), exibição (`exibirMensagem`, `exibirMensagemLonga` com `JScrollPane`, `exibirErro`) e menus (`exibirMenu` horizontal, `exibirMenuVertical` para menus longos). Usa `try-catch` em `NumberFormatException` para impedir que entradas inválidas quebrem a execução.

- **`Menu`**: classe dedicada ao fluxo de interface. Recebe o `SistemaAnfitrite` no construtor e expõe `iniciar()` mais um método por funcionalidade. Separada do `Main` para aplicar responsabilidade única — apresentação isolada da inicialização.

- **`Main`**: ponto de entrada minimalista. Instancia o sistema, carrega dados iniciais e delega ao `Menu`. Não contém lógica de negócio nem de apresentação.

## 3. Descrição e justificativa das interfaces

O projeto possui **duas hierarquias de herança** que se complementam:

1. **Hierarquia de ativos** — `AtivoMonitoramento` → `SateliteOrbital`, `BoiaOceanografica`, `DroneSubmarino`. Modela os instrumentos físicos da rede de monitoramento.
2. **Hierarquia de eventos** — `Evento` → `EventoAmbiental`, `EventoOperacional`. Modela as ocorrências que afetam o sistema.

Ambas usam polimorfismo no IPO: a primeira via `calcularEficiencia()`, a segunda via `calcularImpactoIPO()`.

### Interfaces

- **`Comunicavel`** — define `enviarDados()` e `getForcaSinal()`. Implementada por classes de **hierarquias diferentes**: as três filhas de `AtivoMonitoramento` e também por `RegiaoOceanica`, que está fora da hierarquia de ativos. "Ser capaz de emitir dados/status" é um comportamento que vale para instrumentos *e* para regiões — duas árvores conceituais distintas — exatamente o cenário onde interface > herança. Cada implementação é radicalmente diferente: banda Ka, rádio marítimo, sonar acústico, boletim regional.

- **`Recarregavel`** — define `recarregar(double)` e `estimarTempoRecarga()`. Implementada apenas por `BoiaOceanografica` (recarga solar) e `DroneSubmarino` (estação de docking). **Não** pelo satélite. Esta é a justificativa central para usar interface em vez de herança: nem todo ativo é recarregável. Se "recarregável" estivesse na superclasse, satélites herdariam um comportamento que não fazem sentido para eles. Se criássemos uma classe intermediária `AtivoRecarregavel`, criaríamos um nível artificial de hierarquia. Interface resolve sem violar a árvore — o sistema documenta visualmente a regra ao usar `instanceof Recarregavel` na função de recarga.

## 4. Descrição do IPO

O **Índice de Prontidão Operacional** é calculado a partir de três dimensões:

1. **Saúde da Frota (40%)** — média do nível de bateria combinada com a proporção de ativos operacionais. Maior peso porque sem frota saudável o monitoramento não acontece, independentemente do resto.
2. **Cobertura de Regiões (35%)** — proporção de regiões oceânicas cadastradas que estão sendo monitoradas. Mede se a infraestrutura está cumprindo seu propósito.
3. **Pressão de Eventos (25%)** — inicia em 100 e perde pontos conforme o impacto acumulado dos eventos registrados. O impacto de cada evento é calculado polimorficamente: eventos ambientais consideram a área afetada, eventos operacionais consideram se há um ativo específico identificado. Peso menor porque eventos são consequência, não causa.

**Faixas:**
- 🟢 **VERDE (75–100):** Operação plena — frota saudável, boa cobertura, poucos eventos.
- 🟡 **AMARELO (40–74):** Operação parcial — degradação em alguma dimensão.
- 🔴 **VERMELHO (0–39):** Crise operacional — múltiplos fatores comprometidos.

**Por que esses fatores?** Cobrem as três perguntas críticas: *temos recursos?* (frota), *estamos usando?* (cobertura), *o que está dando errado?* (eventos). Os pesos refletem precedência causal: sem o primeiro, os outros não existem.

## 5. Decisão de design mais relevante

A decisão mais importante foi **não colocar `recarregar()` na superclasse `AtivoMonitoramento`**. Inicialmente parecia natural — todo equipamento tem bateria, então recarregar seria universal. Mas ao detalhar o domínio, satélites orbitais têm fonte de energia permanente: a operação "recarregar" simplesmente não existe para eles. Colocar na superclasse forçaria o satélite a implementar um método sem semântica — sinal de que a abstração estava errada.

A solução foi promover `Recarregavel` a interface, implementada só por quem realmente recarrega. Isso preservou a hierarquia limpa e tornou a regra explícita no código. Materializa o princípio "prefira interfaces a herança quando o comportamento atravessa parcialmente a hierarquia".

## 6. Respostas às perguntas-guia da avaliação

**O que mudaria se uma das classes filhas fosse removida?** O sistema continuaria funcional, pois o `Main`, o `Menu` e o `SistemaAnfitrite` programam contra a abstração `AtivoMonitoramento` e contra as interfaces. Bastaria remover a opção correspondente no `cadastrarAtivo()` do Menu. Os cálculos polimórficos (IPO, listagens, eficiência) continuariam operando — esse é o ganho do polimorfismo.

**Se surgisse um novo tipo de entidade (ex: ROV de superfície), o que precisaria mudar?** Criar uma nova classe filha de `AtivoMonitoramento`, implementar `calcularEficiencia()` e `getTipo()`, decidir quais interfaces implementar e adicionar a opção no menu de cadastro. Nenhum cálculo existente precisaria ser alterado — princípio aberto/fechado.

**Como o histórico de eventos afeta o sistema?** Os eventos entram no cálculo do IPO via `calcularPressaoEventos()` — quanto maior a severidade acumulada, menor essa dimensão e menor o IPO final. Se nenhum evento foi registrado, `calcularPressaoEventos()` retorna 100 (pressão neutra), e o IPO depende só de frota e cobertura.

**Por que `calcularIndiceQualidadeAgua` está na Boia?** Porque depende de `temperaturaAgua` e `salinidade`, que são atributos exclusivos da boia. Colocar em outra classe quebraria o encapsulamento (a outra classe precisaria de getters externos para acessar dados que não lhe pertencem) e violaria responsabilidade única.

**Como o cálculo específico de cada ativo funciona e por que está nessa classe?** Cada filha de `AtivoMonitoramento` tem um cálculo que só faz sentido para ela: o satélite calcula a cobertura diária (área × passagens), a boia o índice de qualidade da água (faixas de temperatura e salinidade) e o drone o alcance de missão (autonomia × velocidade × bateria). Cada cálculo está na classe que possui os atributos de que ele depende — exatamente para preservar o encapsulamento. A novidade é que o método abstrato `descreverCalculoEspecifico()`, declarado na classe base, força cada filha a saber formatar e descrever o seu próprio resultado. Assim, quando o `Menu` precisa exibir o cálculo específico de um ativo qualquer, ele apenas chama `a.descreverCalculoEspecifico()` sem testar o tipo concreto: o polimorfismo escolhe a implementação certa em tempo de execução. Antes dessa mudança o `Menu` usava uma cadeia `instanceof` + cast para decidir qual cálculo chamar, o que centralizava no `Menu` um conhecimento que pertence às classes de ativo e quebrava o polimorfismo. Com o método na base, adicionar um novo tipo de ativo não exige tocar no `Menu` — basta a nova classe implementar o seu próprio `descreverCalculoEspecifico()` (princípio aberto/fechado).
