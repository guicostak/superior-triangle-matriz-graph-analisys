import java.util.*;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine().trim();

            if (linha.isEmpty()) continue;

            int numeroVertices;
            try {
                numeroVertices = Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                continue;
            }

            if (numeroVertices < 2) break;

            int totalLinhas = numeroVertices - 1;
            int[][] matriz = new int[totalLinhas][];

            for (int i = 0; i < totalLinhas; i++) {
                if (!sc.hasNextLine()) break;

                String linhaMatriz = sc.nextLine().trim();
                while (linhaMatriz.isEmpty() && sc.hasNextLine()) {
                    linhaMatriz = sc.nextLine().trim();
                }

                String[] elementos = linhaMatriz.split(" ");
                matriz[i] = new int[elementos.length];
                for (int j = 0; j < elementos.length; j++) {
                    matriz[i][j] = Integer.parseInt(elementos[j]);
                }
            }

            String resultado = gerarResultados(matriz);
            System.out.println(resultado);
        }
    }

    public static String gerarResultados(int[][] matriz) {
        List<Integer> resultados = new ArrayList<>();

        int[][] adj = mapCompactaToAdjacencia(matriz);

        resultados.add(isConexa(adj));
        resultados.add(isBipartido(adj));
        resultados.add(temCiclo((adj)));
        resultados.add(isBipartidoCompleto((adj)));

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < resultados.size(); i++) {
            sb.append(resultados.get(i));
            if (i != resultados.size() - 1) sb.append(" ");
        }

        return sb.toString();
    }

    public static int isConexa(int[][] adj) {
        int n = adj.length;
        boolean[] visitado = new boolean[n];
        visitar(0, adj, visitado);

        for (boolean v : visitado) {
            if (!v) return 0;
        }
        return 1;
    }

    public static int isBipartido(int[][] adj) {
        int n = adj.length;
        int[] cor = new int[n];
        Arrays.fill(cor, -1);

        for (int i = 0; i < n; i++) {
            if (cor[i] == -1) {
                if (dfsBipartido(i, 0, cor, adj)) {
                    return 0;
                }
            }
        }

        return 1;
    }

    public static int temCiclo(int[][] adj) {
        int n = adj.length;
        boolean[] visitado = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visitado[i]) {
                if (dfsCiclo(i, -1, visitado, adj)) {
                    return 1; // Tem ciclo
                }
            }
        }

        return 0;
    }

    public static int isBipartidoCompleto(int[][] adj) {
        int n = adj.length;
        int[] cor = new int[n];

        Queue<Integer> fila = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (cor[i] == 0) {
                cor[i] = 1;
                fila.add(i);

                while (!fila.isEmpty()) {
                    int v = fila.poll();

                    for (int u = 0; u < n; u++) {
                        if (adj[v][u] != 0) {
                            if (cor[u] == 0) {
                                cor[u] = -cor[v];
                                fila.add(u);
                            } else if (cor[u] == cor[v]) {
                                return 0;
                            }
                        }
                    }
                }
            }
        }

        List<Integer> A = new ArrayList<>();
        List<Integer> B = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (cor[i] == 1) A.add(i);
            else B.add(i);
        }

        for (int a : A) {
            for (int b : B) {
                if (adj[a][b] == 0) return 0;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (adj[i][j] != 0 && cor[i] == cor[j]) {
                    return 0;
                }
            }
        }

        return 1;
    }

    private static boolean dfsCiclo(int v, int pai, boolean[] visitado, int[][] adj) {
        visitado[v] = true;

        for (int u = 0; u < adj.length; u++) {
            if (adj[v][u] != 0) {
                if (!visitado[u]) {
                    if (dfsCiclo(u, v, visitado, adj)) {
                        return true;
                    }
                } else if (u != pai) {
                    return true;
                }
            }
        }

        return false;
    }


    private static boolean dfsBipartido(int v, int c, int[] cor, int[][] adj) {
        cor[v] = c;

        for (int u = 0; u < adj.length; u++) {
            if (adj[v][u] != 0) {
                if (cor[u] == -1) {
                    if (dfsBipartido(u, 1 - c, cor, adj)) {
                        return true;
                    }
                } else if (cor[u] == c) {
                    return true;
                }
            }
        }

        return false;
    }

    private static void visitar(int v, int[][] adj, boolean[] visitado) {
        visitado[v] = true;
        for (int i = 0; i < adj.length; i++) {
            if (adj[v][i] != 0 && !visitado[i]) {
                visitar(i, adj, visitado);
            }
        }
    }

    public static int[][] mapCompactaToAdjacencia(int[][] compacta) {
        int n = compacta.length + 1;
        int[][] adj = new int[n][n];

        for (int i = 0; i < compacta.length; i++) {
            for (int j = 0; j < compacta[i].length; j++) {
                if (compacta[i][j] != -1) {
                    int u = i;
                    int v = i + j + 1;
                    adj[u][v] = compacta[i][j];
                    adj[v][u] = compacta[i][j];
                }
            }
        }

        return adj;
    }
}
