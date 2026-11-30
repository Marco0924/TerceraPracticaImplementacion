import java.util.ArrayList;

public class MinHeap {

    // Atributos
    private ArrayList<Integer> monticulo;

    // Metodos
    // Constructor
    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    // Operaciones
    private boolean estaVacio(){
        return monticulo.isEmpty();
    }

    private int getPadre(int i) {
        return (i - 1)/2;
    }

    private int getIzq (int i) {
        return (2 * i) + 1;
    }

    private int getDer(int i) {
        return (2 * i) + 2;
    }

    public void insertar(int nodo) {
        if (nodo < 0) {
            System.out.println("El monticulo no puede almacenar datos negativos.\n");
            return;
        }
        monticulo.add(nodo);
        // Invocar upHeapify() sobre la casilla del nodo recien ingresado
        upHeapify(monticulo.size() - 1);
    }

    private void upHeapify (int i) {
        // Caso base: la cima no tiene padre
        if (i <= 0) {
            return;
        }
        int padre = getPadre(i);
        // Si el nodo es menor que su padre, se intercambian y se repite el proceso desde la posicion del padre
        if (monticulo.get(i) < monticulo.get(padre)) {
            int temp = monticulo.get(i);
            monticulo.set(i, monticulo.get(padre));
            monticulo.set(padre, temp);
            upHeapify(padre);
        }
    }

    public int pop() {
        if (estaVacio()){
            System.out.println("El monticulo esta vacio.\n ");
            return -1;
        }
        int temp = monticulo.getFirst();
        int ultimo = monticulo.removeLast();
        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            // Invocar downHeapify sobre la cima tras enviar al inicio del array el elemento de la ultima casilla
            downHeapify(0);
        }
        return temp;
    }

    private void downHeapify(int i){
        int izq = getIzq(i);
        int der = getDer(i);
        int menor = i;

        // Se busca el menor entre el nodo y sus hijos (si existen)
        if (izq < monticulo.size() && monticulo.get(izq) < monticulo.get(menor)) {
            menor = izq;
        }
        if (der < monticulo.size() && monticulo.get(der) < monticulo.get(menor)) {
            menor = der;
        }

        // Si algun hijo es menor, se intercambia y se repite el proceso desde la posicion del hijo
        if (menor != i) {
            int temp = monticulo.get(i);
            monticulo.set(i, monticulo.get(menor));
            monticulo.set(menor, temp);
            downHeapify(menor);
        }
    }

    public int peek(){
        if (estaVacio()) {
            System.out.println("El monticulo esta vacio.\n");
            return -1;
        }
        return monticulo.getFirst();
    }

    public void heapify (int[] arreglo) {
        // Verificar que el parametro arreglo no contenga numeros negativos
        for (int numero : arreglo) {
            if (numero < 0) {
                System.out.println("El monticulo no puede almacenar datos negativos.\n");
                return;
            }
        }
        // Vaciar lo que actualmente haya en el atributo
        monticulo.clear();
        // Copiar los contenidos del arreglo en el atributo monticulo
        for (int numero : arreglo) {
            monticulo.add(numero);
        }
        // Ordenar para que cumpla con el principio de ordenamiento:
        // se aplica downHeapify desde el ultimo nodo con hijos hasta la cima
        for (int i = (monticulo.size() / 2) - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

}