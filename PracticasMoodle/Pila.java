import java.util.Scanner;

public class Pila {

    private int[] datos;
    private int tope;
    private int capacidad;

    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.datos = new int[capacidad];
        this.tope = -1;
    }

    public void push(int valor) {
        if (isFull()) {
            System.out.println("llena");
            return;
        }
        tope++;
        datos[tope] = valor;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("vacia");
            return -1;
        }
        int valor = datos[tope];
        tope--;
        return valor;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("vacia");
            return -1;
        }
        return datos[tope];
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public boolean isFull() {
        return tope == capacidad - 1;
    }

    public int size() {
        return tope + 1;
    }

    public void mostrar() {
        if (isEmpty()) {
            System.out.println("vacia");
            return;
        }
        for (int i = tope; i >= 0; i--) {
            System.out.print(datos[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pila pila = new Pila(5);
        int opcion;

        do {
            System.out.println("1push 2pop 3peek 4show 5exit");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("val ");
                    int valor = sc.nextInt();
                    pila.push(valor);
                    break;
                case 2:
                    System.out.println(pila.pop());
                    break;
                case 3:
                    System.out.println(pila.peek());
                    break;
                case 4:
                    pila.mostrar();
                    break;
            }
        } while (opcion != 5);

        sc.close();
    }
}