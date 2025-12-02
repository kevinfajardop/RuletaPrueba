import java.util.Scanner;

public class RuletaM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ruleta ruleta = new Ruleta();
        int credito = 20;

        // Arreglo unidimensional: historial de resultados
        int[] historial = new int[10];
        int indiceHistorial = 0;

        // Arreglo bidimensional: apuestas de hasta 3 jugadores (jugad1or x [dato, tipo])
        // tipo 0 = número, tipo 1 = color
        int[][] apuestasJugadores = new int[3][2];

        // Arreglo tridimensional: 5 rondas x 3 jugadores x 2 datos (numero/color y apuesta)
        int[][][] apuestasRondas = new int[5][3][2];
        int ronda = 0;

        System.out.println("!!! RULETA con LISTAS + ARREGLOS !!!");
        System.out.println("Tienes " + credito + " créditos.");

        while (credito > 0 && ronda < 5) {
            System.out.println("\nRONDA " + (ronda + 1));
            System.out.println("1. Apostar a número (0-36)");
            System.out.println("2. Apostar a color (rojo/negro/verde)");
            System.out.println("0. Salir");
            System.out.print("Elige: ");
            int opcion = sc.nextInt();

            if (opcion == 0) break;

            System.out.print("¿Cuántos créditos quieres apostar?: ");
            int apuesta = sc.nextInt();
            if (apuesta > credito) {
                System.out.println("!! No tienes suficientes créditos. !!");
                continue;
            }

            // Girar la ruleta
            Nodo resultado = ruleta.girar();
            

            boolean gano = false;

            if (opcion == 1) { // Apostar a número
                System.out.print("- Elige un número (0-36): -");
                int numero = sc.nextInt();

                if (numero == resultado.numero) {
                    int ganancia = apuesta * 35;
                    credito += ganancia;
                    System.out.println(" La ruleta salió en: " + resultado.numero + " (" + resultado.color + ")");
                    System.out.println("¡Ganaste! +" + ganancia);
                    gano = true;
                } else {
                    credito -= apuesta;
                    System.out.println("La ruleta salió en: " + resultado.numero + " (" + resultado.color + ")");
                    System.out.println("¡Perdiste.!");
                }

                // Guardar apuesta en arrays
                apuestasJugadores[0][0] = numero;
                apuestasJugadores[0][1] = apuesta;
                apuestasRondas[ronda][0][0] = numero;
                apuestasRondas[ronda][0][1] = apuesta;

            } else if (opcion == 2) { // Apostar a color
                System.out.print("Elige color (rojo/negro/verde): ");
                String color = sc.next().toLowerCase();

                if (color.equals(resultado.color)) {
                    int ganancia = apuesta * 2;
                    credito += ganancia;
                    System.out.println("La ruleta salió en: " + resultado.numero + " (" + resultado.color + ")");
                    System.out.println("¡Ganaste! +" + ganancia);
                    gano = true;
                    
                } else {
                    credito -= apuesta;
                    System.out.println("La ruleta salió en: " + resultado.numero + " (" + resultado.color + ")");
                    System.out.println("!Perdiste¡");
                    
                }

                // Guardar apuesta en arrays (para color guardamos 1=rojo, 2=negro, 3=verde por simplicidad)
                int valorColor = color.equals("rojo") ? 1 : (color.equals("negro") ? 2 : 3);
                apuestasJugadores[0][0] = valorColor;
                apuestasJugadores[0][1] = apuesta;
                apuestasRondas[ronda][0][0] = valorColor;
                apuestasRondas[ronda][0][1] = apuesta;
            }

            // Guardar en historial (array 1D)
            historial[indiceHistorial % historial.length] = resultado.numero;
            indiceHistorial++;

            ronda++;
            System.out.println("Créditos actuales: " + credito);
        }

        // Mostrar historial de resultados
        System.out.println("\n--- Historial de los últimos giros: ---");
        for (int h : historial) {
            System.out.print(h + " ");
        }

        System.out.println("\n\nJuego terminado. Créditos finales: " + credito);
        sc.close();
    }
}
