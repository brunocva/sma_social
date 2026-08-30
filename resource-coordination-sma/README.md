# Resource Coordination SMA

Protótipo Java isolado para executar ciclos de decisão de recursos sobre um grafo ponderado não direcionado. Não há interface gráfica, mapas reais, APIs externas, banco de dados ou aprendizado de máquina.

## Requisitos e comandos

Java 8+ e Maven 3.9+.

```powershell
cd resource-coordination-sma
mvn test
mvn -q exec:java -Dexec.mainClass=br.edu.prototype.resourcecoordination.IndividualRunRunner -Dexec.args="NORMAL SEM_COORDENACAO 1"
mvn -q exec:java -Dexec.mainClass=br.edu.prototype.resourcecoordination.BatchExperimentRunner -Dexec.args="2 resultados-piloto.csv"
mvn -q exec:java -Dexec.mainClass=br.edu.prototype.resourcecoordination.BatchExperimentRunner
```

O último comando executa a bateria definitiva de 4 cenários × 2 condições × 10 repetições e grava `resultados-recursos.csv` no diretório corrente. O comando com `2` é o piloto de 16 execuções.

## Classes

- `GrafoRegioes`: grafo e Dijkstra, inclusive bloqueio de arestas.
- `Demanda`, `Recurso`, `RunMetrics`: estado e dados do experimento.
- `RecursoAgent`, `CoordenadorAgent`, `AmbienteAgent`, `ObservadorAgent`: papéis de agentes. `FipaAclMessage` torna explícitas as mensagens `PROPOSE` e `INFORM` entre esses papéis no processo local.
- `ExperimentFactory`, `BatchExperimentRunner`, `IndividualRunRunner`: criação determinística e execução.
- `CsvValidation`: validação somente-leitura do CSV após cada bateria.

Uma rodada é um ciclo de decisão/alocação, não tempo físico. Uma atribuição calcula Dijkstra, soma imediatamente o custo, atende a demanda e atualiza a localização; o recurso volta a estar disponível no ciclo seguinte.

## Grafo

Nós: A, B, C, D, E, F, G, H, I, J.

| Aresta | Custo | Aresta | Custo |
|---|---:|---|---:|
| A-B | 2 | B-C | 2 |
| C-D | 3 | A-E | 3 |
| B-F | 2 | C-G | 2 |
| D-H | 3 | E-F | 2 |
| F-G | 2 | G-H | 2 |
| E-I | 3 | F-I | 2 |
| F-J | 4 | G-J | 2 |
| H-J | 3 | I-J | 2 |

Em `OBSTRUCAO`, F-G é bloqueada e Dijkstra recalcula os caminhos.

## Cenários e seed

`NORMAL`: 4 recursos em A/D/G/J e 8 demandas. `ALTA_DEMANDA`: mesmas posições e 14 demandas. `RECURSOS_CONCENTRADOS`: recursos em A/A/B/B e 8 demandas. `OBSTRUCAO`: posições A/D/G/J, 8 demandas e F-G bloqueada. As demandas são pseudoaleatórias nos nós A–J e podem compartilhar nó.

`seed = 20260830 + scenarioIndex * 1000 + repetition`. Cada par COM/SEM de um cenário/repetição usa a mesma seed e, portanto, o mesmo conjunto inicial de demandas.

## Coordenação e métricas

Em `SEM_COORDENACAO`, cada recurso livre recebe o mesmo snapshot e propõe a demanda de menor custo. Empates usam PRNG derivado da seed. Para N propostas sobre a mesma demanda na rodada, `allocation_conflicts += N - 1`; vence menor custo e depois desempate reproduzível pela seed. Em `COM_COORDENACAO`, o Coordenador usa a estratégia gulosa especificada: menor par recurso-demanda, remove ambos e repete. As atribuições são únicas no ciclo.

O CSV bruto possui: `run_id`, cenário, condição, repetição, seed, totais de recursos/demandas, atendidas/não atendidas, conflitos, distância total, distância média por atendimento, rodadas e razão de término. `total_distance` é a soma dos custos efetivamente atendidos; `average_distance_per_service = total_distance / demands_served`; `rounds` é a quantidade de ciclos; a razão é `ALL_DEMANDS_SERVED` ou `MAX_ROUNDS_REACHED` (limite 100).
