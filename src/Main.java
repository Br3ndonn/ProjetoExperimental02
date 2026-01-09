import grafo.*;
import java.io.*;
import java.util.*;

/**
 * Problema Real: Análise de Rotas em Redes de Computadores
 *
 * INTERPRETAÇÃO DOS CONCEITOS:
 * - Vértice (Nó): Representa um dispositivo de rede (roteador ou servidor)
 * - Aresta: Representa uma conexão de rede entre dois dispositivos
 * - Peso da Aresta: Representa a latência (tempo de propagação) em milissegundos
 *
 * PROBLEMA ABSTRATO:
 * Dado um conjunto de roteadores e servidores interconectados, encontrar o caminho
 * de menor latência entre um roteador de origem e um servidor de destino.
 *
 * SOLUÇÃO:
 * Algoritmo de Dijkstra - Calcula o caminho de menor custo (menor latência) entre
 * um nó origem e todos os outros nós da rede, permitindo identificar a rota mais
 * eficiente para transmissão de dados.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("ANÁLISE DE ROTAS EM REDES DE COMPUTADORES");
        System.out.println("Algoritmo: Dijkstra (Menor Caminho)");
        System.out.println("=".repeat(70));
        System.out.println();

        // Criar o grafo da rede
        Grafo<String> redeComputadores = new Grafo<>();

        // Carregar a topologia da rede do arquivo
        try {
            carregarRedeDoArquivo(redeComputadores, "rede.txt");
            System.out.println("✓ Topologia da rede carregada com sucesso!\n");
        } catch (IOException e) {
            System.err.println("Erro ao carregar arquivo de rede: " + e.getMessage());
            return;
        }

        // Criar instância do algoritmo de Dijkstra
        Djikstra<String> dijkstra = new Djikstra<>();

        // Executar testes de roteamento
        System.out.println("-".repeat(70));
        System.out.println("TESTES DE ROTEAMENTO");
        System.out.println("-".repeat(70));
        System.out.println();

        // Teste 1: Rota de R1 para SRV1
        executarTeste(redeComputadores, dijkstra, "R1", "SRV1",
                      "Buscar melhor rota do Roteador 1 para Servidor 1");

        // Teste 2: Rota de R1 para SRV2
        executarTeste(redeComputadores, dijkstra, "R1", "SRV2",
                      "Buscar melhor rota do Roteador 1 para Servidor 2");

        // Teste 3: Rota de R2 para SRV1
        executarTeste(redeComputadores, dijkstra, "R2", "SRV1",
                      "Buscar melhor rota do Roteador 2 para Servidor 1");

        // Teste 4: Análise de múltiplos destinos a partir de R1
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ANÁLISE COMPLETA DE ROTAS A PARTIR DE R1");
        System.out.println("=".repeat(70));
        analisarTodasRotas(redeComputadores, "R1");

        System.out.println("\n" + "=".repeat(70));
        System.out.println("ANÁLISE CONCLUÍDA");
        System.out.println("=".repeat(70));
    }

    /**
     * Carrega a topologia da rede de um arquivo texto
     */
    private static void carregarRedeDoArquivo(Grafo<String> grafo, String nomeArquivo)
            throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo));
        String linha;
        int conexoesCarregadas = 0;
        Set<String> dispositivos = new HashSet<>();

        while ((linha = reader.readLine()) != null) {
            // Ignorar linhas vazias e comentários
            linha = linha.trim();
            if (linha.isEmpty() || linha.startsWith("#")) {
                continue;
            }

            String[] partes = linha.split("\\s+");
            if (partes.length >= 3) {
                String origem = partes[0];
                String destino = partes[1];
                double latencia = Double.parseDouble(partes[2]);

                // Adicionar vértices se não existirem
                grafo.addVertice(origem);
                grafo.addVertice(destino);

                // Adicionar aresta
                grafo.addAresta(origem, destino, latencia);

                dispositivos.add(origem);
                dispositivos.add(destino);
                conexoesCarregadas++;
            }
        }
        reader.close();

        System.out.println("Dispositivos na rede: " + dispositivos.size());
        System.out.println("Conexões carregadas: " + conexoesCarregadas);
    }

    /**
     * Executa um teste de roteamento específico
     */
    private static void executarTeste(Grafo<String> grafo, Djikstra<String> dijkstra,
                                     String origem, String destino, String descricao) {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("TESTE: " + descricao);
        System.out.println("-".repeat(70));
        System.out.println("Origem: " + origem);
        System.out.println("Destino: " + destino);

        // Calcular menor caminho
        dijkstra.calcularMenorCaminho(grafo, origem);

        // Obter vértice de destino
        Vertice<String> verticeDestino = grafo.getVertice(destino);

        if (verticeDestino.distanciaMinima == Double.POSITIVE_INFINITY) {
            System.out.println("\n⚠ RESULTADO: Não há caminho disponível!");
        } else {
            List<String> caminho = dijkstra.getCaminhoPara(verticeDestino);

            System.out.println("\n✓ ROTA ENCONTRADA:");
            System.out.println("  Caminho: " + String.join(" → ", caminho));
            System.out.println("  Latência Total: " +
                             String.format("%.2f ms", verticeDestino.distanciaMinima));

            // Exibir detalhes do caminho
            System.out.println("\n  Detalhes da Rota:");
            for (int i = 0; i < caminho.size() - 1; i++) {
                Vertice<String> atual = grafo.getVertice(caminho.get(i));
                String proximo = caminho.get(i + 1);

                for (Aresta<String> aresta : atual.arestas) {
                    if (aresta.destino.dado.equals(proximo)) {
                        System.out.println("    " + caminho.get(i) + " → " +
                                         proximo + ": " + aresta.peso + " ms");
                        break;
                    }
                }
            }
        }
    }

    /**
     * Analisa todas as rotas possíveis a partir de uma origem
     */
    private static void analisarTodasRotas(Grafo<String> grafo, String origem) {
        Djikstra<String> dijkstra = new Djikstra<>();
        dijkstra.calcularMenorCaminho(grafo, origem);

        System.out.println("\nOrigem: " + origem);
        System.out.println("\nTabela de Roteamento:");
        System.out.println(String.format("%-12s %-20s %s", "DESTINO", "LATÊNCIA (ms)", "PRÓXIMO SALTO"));
        System.out.println("-".repeat(70));

        String[] dispositivos = {"R1", "R2", "R3", "R4", "R5", "R6", "SRV1", "SRV2"};

        for (String destino : dispositivos) {
            if (destino.equals(origem)) continue;

            Vertice<String> vertice = grafo.getVertice(destino);
            if (vertice != null && vertice.distanciaMinima != Double.POSITIVE_INFINITY) {
                List<String> caminho = dijkstra.getCaminhoPara(vertice);
                String proximoSalto = caminho.size() > 1 ? caminho.get(1) : "-";

                System.out.println(String.format("%-12s %-20s %s",
                    destino,
                    String.format("%.2f", vertice.distanciaMinima),
                    proximoSalto));
            }
        }
    }
}