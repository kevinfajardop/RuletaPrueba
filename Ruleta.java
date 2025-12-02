
import java.util.Random;

// Nodo de lista enlazada circular
class Nodo {
    int numero;
    String color;
    Nodo siguiente;

    public Nodo(int numero, String color) {
        this.numero = numero;
        this.color = color;
        this.siguiente = null;
    }
}

class Ruleta {
    private Nodo inicio;
    private int totalNumeros = 37;

    public Ruleta() {
        construirRuleta();
    }

    private void construirRuleta() {
        Nodo anterior = null;
        for (int i = 0; i < totalNumeros; i++) {
            String color = getColor(i);
            Nodo nuevo = new Nodo(i, color);

            if (inicio == null) {
                inicio = nuevo;
            } else {
                anterior.siguiente = nuevo;
            }
            anterior = nuevo;
        }
        anterior.siguiente = inicio; // circular
    }

    private String getColor(int numero) {
        if (numero == 0) return "verde";
        else if (numero % 2 == 0) return "negro";
        else return "rojo";
    }

    public Nodo girar() {
        Random rand = new Random();
        int pasos = rand.nextInt(totalNumeros * 3) + 1;
        Nodo actual = inicio;
        for (int i = 0; i < pasos; i++) {
            actual = actual.siguiente;
        }
        return actual;
    }
}
