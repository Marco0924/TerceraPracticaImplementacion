import java.util.Scanner;

public class Main {

    // Scanner compartido para leer la entrada del usuario
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Se crea el monticulo y se lanza el menu interactivo
        MinHeap heap = new MinHeap();
        menu(heap);
        scanner.close();
    }

    /**
     * Muestra el menu de opciones en un ciclo hasta que el usuario decide salir.
     */
    public static void menu(MinHeap heap) {
        int opcion;
        do {
            System.out.println("========== MONTICULO MINIMO ==========");
            System.out.println("1. Insertar un numero");
            System.out.println("2. Eliminar el minimo (cima)");
            System.out.println("3. Ver el minimo (peek)");
            System.out.println("4. Construir monticulo desde un arreglo (heapify)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();
            System.out.println();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el numero a insertar: ");
                    int nuevo = leerEntero();
                    if (nuevo == Integer.MIN_VALUE) {
                        System.out.println("Entrada invalida.\n");
                    } else {
                        heap.insertar(nuevo);
                        System.out.println("Operacion finalizada.\n");
                    }
                    break;
                case 2:
                    int eliminado = heap.pop();
                    // pop() retorna -1 cuando el monticulo esta vacio (y ya imprime el aviso)
                    if (eliminado != -1) {
                        System.out.println("Elemento eliminado: " + eliminado + "\n");
                    }
                    break;
                case 3:
                    int cima = heap.peek();
                    if (cima != -1) {
                        System.out.println("El minimo es: " + cima + "\n");
                    }
                    break;
                case 4:
                    construirDesdeArreglo(heap);
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.\n");
            }
        } while (opcion != 0);
    }

    /**
     * Pide al usuario una lista de numeros separados por espacios,
     * la convierte en arreglo y la envia a heapify().
     */
    private static void construirDesdeArreglo(MinHeap heap) {
        System.out.print("Ingrese los numeros separados por espacios: ");
        String linea = scanner.nextLine().trim();
        if (linea.isEmpty()) {
            System.out.println("No se ingresaron numeros.\n");
            return;
        }
        String[] partes = linea.split("\\s+");
        int[] arreglo = new int[partes.length];
        try {
            for (int i = 0; i < partes.length; i++) {
                arreglo[i] = Integer.parseInt(partes[i]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada invalida: solo se permiten numeros enteros.\n");
            return;
        }
        heap.heapify(arreglo);
        System.out.println("Operacion finalizada.\n");
    }

    /**
     * Lee un entero de la consola. Si la entrada no es valida retorna Integer.MIN_VALUE.
     */
    private static int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }
}