# Análise de Rotas em Redes de Computadores

## Descrição do Problema

Este projeto implementa uma solução para análise de rotas em redes de computadores usando o **Algoritmo de Dijkstra** para encontrar o caminho de menor latência entre dispositivos.

## Interpretação dos Conceitos

### Vértice (Nó)
Representa um **dispositivo de rede**, que pode ser:
- **Roteador** (R1, R2, R3, R4, R5, R6)
- **Servidor** (SRV1, SRV2)

### Aresta
Representa uma **conexão de rede** entre dois dispositivos. Cada aresta possui um peso que indica a latência da conexão.

### Peso da Aresta
Representa a **latência** (tempo de propagação) em **milissegundos** para transmitir dados entre dois dispositivos conectados.

## Problema Abstrato

**Dado:** Um conjunto de roteadores e servidores interconectados em uma rede.

**Objetivo:** Encontrar o caminho de menor latência (custo total mínimo) entre um roteador de origem e um servidor de destino.

**Aplicação Real:** 
- Roteamento eficiente de pacotes de dados
- Otimização de comunicação entre servidores
- Redução de latência em aplicações críticas
- Balanceamento de carga em redes

## Solução: Algoritmo de Dijkstra

O **Algoritmo de Dijkstra** é um algoritmo guloso que calcula o caminho mais curto de um nó origem para todos os outros nós em um grafo ponderado com pesos não-negativos.

### Como funciona:
1. Define a distância da origem para si mesma como 0
2. Define todas as outras distâncias como infinito
3. Marca todos os vértices como não visitados
4. Seleciona o vértice não visitado com menor distância
5. Atualiza as distâncias dos vizinhos
6. Marca o vértice atual como visitado
7. Repete até processar todos os vértices

### Complexidade:
- **Tempo:** O(E log V) com Priority Queue
  - E = número de arestas
  - V = número de vértices
- **Espaço:** O(V)

## Estrutura do Projeto

```
ProjetoExperimental02/
├── src/
│   ├── Main.java           # Classe principal com testes
│   └── grafo/
│       ├── Grafo.java      # Estrutura do grafo
│       ├── Vertice.java    # Representa um nó da rede
│       ├── Aresta.java     # Representa uma conexão
│       └── Djikstra.java   # Implementação do algoritmo
└── rede.txt                # Arquivo com topologia da rede
```

## Formato do Arquivo de Rede (rede.txt)

```
ORIGEM DESTINO LATENCIA(ms)
R1 R2 10
R1 R3 15
...
```

- **ORIGEM:** Dispositivo de origem
- **DESTINO:** Dispositivo de destino
- **LATENCIA:** Tempo de propagação em milissegundos
- Linhas iniciadas com `#` são comentários

## Como Executar

### Compilar:
```bash
cd src
javac Main.java grafo\*.java
```

### Executar:
```bash
cd ..
java -cp src Main
```

## Resultados dos Testes

O programa executa os seguintes testes:

1. **Teste 1:** Melhor rota de R1 para SRV1
   - Resultado: R1 → R4 → SRV1 (28ms)

2. **Teste 2:** Melhor rota de R1 para SRV2
   - Resultado: R1 → R2 → R5 → SRV2 (45ms)

3. **Teste 3:** Melhor rota de R2 para SRV1
   - Resultado: R2 → R1 → R4 → SRV1 (38ms)

4. **Teste 4:** Análise completa de rotas a partir de R1
   - Tabela de roteamento com todos os destinos possíveis

## Topologia da Rede

```
        R1 -----(10)------ R2
       /|\                  |
    (15)|(20)            (25)
      / |  \               |
    R3  |   R4            R5
     |  |    |             |
   (30) |   (8)         (10)
     |  |    |             |
     |  +---SRV1          SRV2
     |       |             |
     +-------R6-----------(12)
           (15)          (22)
```

## Justificativa da Solução

O Algoritmo de Dijkstra é ideal para este problema porque:

1. **Garante o caminho ótimo:** Encontra a rota com menor latência total
2. **Eficiência:** Complexidade logarítmica com Priority Queue
3. **Aplicabilidade real:** Usado em protocolos como OSPF (Open Shortest Path First)
4. **Escalabilidade:** Funciona bem em redes de tamanho médio
5. **Simplicidade:** Implementação direta e compreensível

## Autor

Projeto desenvolvido para a disciplina de Algoritmos e Estruturas de Dados II.

