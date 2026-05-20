import java.util.Arrays;

public class GrafoCampus {
    private String[] edificios;      
    private int[][] matrizAdyacencia; 
    private int cantidadEdificios;
    private int capacidadMaxima;

    private static final int INFINITO = 999999; 

    public GrafoCampus(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        this.edificios = new String[capacidadMaxima];
        this.matrizAdyacencia = new int[capacidadMaxima][capacidadMaxima];
        this.cantidadEdificios = 0;
        inicializarMatriz();
    }

    private void inicializarMatriz() {
        for (int i = 0; i < capacidadMaxima; i++) {
            for (int j = 0; j < capacidadMaxima; j++) {
                if (i == j) {
                    matrizAdyacencia[i][j] = 0;
                } else {
                    matrizAdyacencia[i][j] = INFINITO;
                }
            }
        }
    }

    public void agregarEdificio(String nombre) {
        if (cantidadEdificios >= capacidadMaxima) {
            System.out.println("Error: Capacidad máxima de edificios alcanzada.");
            return;
        }
        if (buscarIndice(nombre) != -1) return;

        edificios[cantidadEdificios] = nombre;
        cantidadEdificios++;
    }

    public void agregarCamino(String origen, String destino, int distancia) {
        int idxOrigen = buscarIndice(origen);
        int idxDestino = buscarIndice(destino);

        if (idxOrigen == -1 && cantidadEdificios < capacidadMaxima) {
            agregarEdificio(origen);
            idxOrigen = buscarIndice(origen);
        }
        if (idxDestino == -1 && cantidadEdificios < capacidadMaxima) {
            agregarEdificio(destino);
            idxDestino = buscarIndice(destino);
        }

        if (idxOrigen != -1 && idxDestino != -1) {
            matrizAdyacencia[idxOrigen][idxDestino] = distancia;
            matrizAdyacencia[idxDestino][idxOrigen] = distancia;
        }
    }

    private int buscarIndice(String nombre) {
        for (int i = 0; i < cantidadEdificios; i++) {
            if (edificios[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    public void mostrarMatrizAdyacencia() {
        if (cantidadEdificios == 0) {
            System.out.println("El grafo está vacío.");
            return;
        }

        System.out.println("\n--- MATRIZ DE DISTANCIAS DEL CAMPUS (Grafo) ---");
        System.out.print(String.format("%-15s", ""));
        for (int i = 0; i < cantidadEdificios; i++) {
            System.out.print(String.format("%-15s", edificios[i]));
        }
        System.out.println();

        for (int i = 0; i < cantidadEdificios; i++) {
            System.out.print(String.format("%-15s", edificios[i]));
            for (int j = 0; j < cantidadEdificios; j++) {
                if (matrizAdyacencia[i][j] == INFINITO) {
                    System.out.print(String.format("%-15s", "INF"));
                } else {
                    System.out.print(String.format("%-15s", matrizAdyacencia[i][j] + "m"));
                }
            }
            System.out.println();
        }
    }

    public void calcularRutaMasCorta(String nombreOrigen, String nombreDestino) {
        int src = buscarIndice(nombreOrigen);
        int dest = buscarIndice(nombreDestino);

        if (src == -1 || dest == -1) {
            System.out.println("Error: Uno o ambos edificios no existen en el mapa.");
            return;
        }

        int n = cantidadEdificios;
        int[] distancias = new int[n];
        boolean[] visitados = new boolean[n];
        int[] padres = new int[n]; 

        Arrays.fill(distancias, INFINITO);
        Arrays.fill(padres, -1);
        distancias[src] = 0;

        for (int i = 0; i < n - 1; i++) {
            int u = encontrarMinimaDistancia(distancias, visitados);
            if (u == -1) break;

            visitados[u] = true;

            for (int v = 0; v < n; v++) {
                if (!visitados[v] && matrizAdyacencia[u][v] != INFINITO && distancias[u] != INFINITO 
                        && distancias[u] + matrizAdyacencia[u][v] < distancias[v]) {
                    distancias[v] = distancias[u] + matrizAdyacencia[u][v];
                    padres[v] = u;
                }
            }
        }

        if (distancias[dest] == INFINITO) {
            System.out.println("No existe un camino transitable entre " + nombreOrigen + " y " + nombreDestino);
        } else {
            System.out.println("\n¡Ruta óptima encontrada!");
            System.out.println("Distancia total mínima: " + distancias[dest] + " metros.");
            System.out.print("Camino a seguir: ");
            imprimirCaminoRecursivo(dest, padres);
            System.out.println();
        }
    }

    private int encontrarMinimaDistancia(int[] distancias, boolean[] visitados) {
        int min = INFINITO;
        int minIndice = -1;

        for (int v = 0; v < cantidadEdificios; v++) {
            if (!visitados[v] && distancias[v] <= min) {
                min = distancias[v];
                minIndice = v;
            }
        }
        return minIndice;
    }

    private void imprimirCaminoRecursivo(int nodoActual, int[] padres) {
        if (nodoActual == -1) {
            return;
        }
        imprimirCaminoRecursivo(padres[nodoActual], padres);
        if (padres[nodoActual] != -1) {
            System.out.print(" -> ");
        }
        System.out.print(edificios[nodoActual]);
    }
}