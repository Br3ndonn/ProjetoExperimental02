# Diagrama da Topologia da Rede

## Visualização ASCII da Rede

```
                      [R1] (Roteador Principal)
                    /   |   \
                 10/  15|    \20
                  /     |     \
              [R2]    [R3]    [R4]---8---[SRV1]
               |      / |       |
              25|  30/ 18|     15|
               |   /    |       |
              [R5]    [R6]-------
               |      / \
              10|   22/ 12\
               |   /     \
            [SRV2]--------
```

## Tabela de Conexões

| Origem | Destino | Latência (ms) | Tipo de Conexão          |
|--------|---------|---------------|--------------------------|
| R1     | R2      | 10            | Roteador ↔ Roteador     |
| R1     | R3      | 15            | Roteador ↔ Roteador     |
| R1     | R4      | 20            | Roteador ↔ Roteador     |
| R2     | R1      | 10            | Roteador ↔ Roteador     |
| R2     | R3      | 12            | Roteador ↔ Roteador     |
| R2     | R5      | 25            | Roteador ↔ Roteador     |
| R3     | R1      | 15            | Roteador ↔ Roteador     |
| R3     | R2      | 12            | Roteador ↔ Roteador     |
| R3     | R4      | 18            | Roteador ↔ Roteador     |
| R3     | R6      | 30            | Roteador ↔ Roteador     |
| R4     | R1      | 20            | Roteador ↔ Roteador     |
| R4     | R3      | 18            | Roteador ↔ Roteador     |
| R4     | SRV1    | 8             | Roteador → Servidor     |
| R5     | R2      | 25            | Roteador ↔ Roteador     |
| R5     | R6      | 22            | Roteador ↔ Roteador     |
| R5     | SRV2    | 10            | Roteador → Servidor     |
| R6     | R3      | 30            | Roteador ↔ Roteador     |
| R6     | R5      | 22            | Roteador ↔ Roteador     |
| R6     | SRV1    | 15            | Roteador → Servidor     |
| R6     | SRV2    | 12            | Roteador → Servidor     |
| SRV1   | R4      | 8             | Servidor → Roteador     |
| SRV1   | R6      | 15            | Servidor → Roteador     |
| SRV2   | R5      | 10            | Servidor → Roteador     |
| SRV2   | R6      | 12            | Servidor → Roteador     |

## Estatísticas da Rede

- **Total de Dispositivos:** 8
  - Roteadores: 6 (R1, R2, R3, R4, R5, R6)
  - Servidores: 2 (SRV1, SRV2)
- **Total de Conexões:** 24 (bidirecional)
- **Latência Mínima:** 8 ms (R4 ↔ SRV1)
- **Latência Máxima:** 30 ms (R3 ↔ R6)
- **Latência Média:** ~15.83 ms

## Caminhos Mais Eficientes (a partir de R1)

| Destino | Caminho                 | Latência Total | Hops |
|---------|-------------------------|----------------|------|
| R2      | R1 → R2                 | 10 ms          | 1    |
| R3      | R1 → R3                 | 15 ms          | 1    |
| R4      | R1 → R4                 | 20 ms          | 1    |
| R5      | R1 → R2 → R5            | 35 ms          | 2    |
| R6      | R1 → R4 → SRV1 → R6     | 43 ms          | 3    |
| SRV1    | R1 → R4 → SRV1          | 28 ms          | 2    |
| SRV2    | R1 → R2 → R5 → SRV2     | 45 ms          | 3    |

## Observações Importantes

1. **Redundância:** A rede possui múltiplos caminhos entre dispositivos, garantindo alta disponibilidade.

2. **Servidor Crítico:** SRV1 tem acesso mais rápido através de R4 (apenas 8ms).

3. **Ponto de Convergência:** R6 serve como hub alternativo para ambos os servidores.

4. **Otimização:** O algoritmo sempre escolhe o caminho com menor latência acumulada, não necessariamente o menor número de hops.

