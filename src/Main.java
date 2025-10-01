import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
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

        resultados.add(isSimple(matriz));
        resultados.add(isRegular(matriz));
        resultados.add(isComplete(matriz));
        resultados.add(isNull(matriz));
        resultados.add(isLinear(matriz));

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < resultados.size(); i++) {
            sb.append(resultados.get(i));
            if (i != resultados.size() - 1) sb.append(" ");
        }

        return sb.toString();
    }

    public static int isSimple(int[][] matriz) {
        return 1;
    }

    public static int isRegular(int[][] matriz) {
        int[] graus = new int[matriz.length + 1];

        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                if(matriz[i][j] > 0 ) {
                    graus[i] ++;
                    graus[i + j + 1] ++;
                }
            }
        }

        int grauRegular = graus[0];

        for(int i = 1; i < graus.length; i++) {
            if(grauRegular != graus[i]) {
                return 0;
            }
        }

        return 1;
    }

    public static int isComplete(int[][] matriz) {
        int[] graus = new int[matriz.length + 1];

        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                if(matriz[i][j] > 0 ) {
                    graus[i] ++;
                    graus[i + j + 1] ++;
                }
            }
        }

        int grauParaCompleto = matriz.length;

        for(int i = 0; i < graus.length; i++) {
            if(grauParaCompleto != graus[i]) {
                return 0;
            }
        }

        return 1;
    }

    public static int isNull(int[][] matriz) {
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                if(matriz[i][j] < 0 ) {
                    return 0;
                }
            }
        }

        return 1;
    }

    public static int isLinear(int[][] matriz) {
        int[][] adj = mapCompactaToAdjacencia(matriz);
        boolean conexo = isConexa(adj);

        if (!conexo) return 0;

        int[] graus = new int[matriz.length + 1];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] > 0) {
                    graus[i]++;
                    graus[i + j + 1]++;
                }
            }
        }

        int countGrauUm = 0;

        for (int grau : graus) {
            if (grau == 1) {
                countGrauUm++;
                if (countGrauUm > 2) return 0;
            } else if (grau > 2) {
                return 0;
            }
        }

        return (countGrauUm == 2) ? 1 : 0;
    }


    public static boolean isConexa(int[][] adj) {
        int n = adj.length;
        boolean[] visitado = new boolean[n];
        visitar(0, adj, visitado);

        for (boolean v : visitado) {
            if (!v) return false;
        }
        return true;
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
