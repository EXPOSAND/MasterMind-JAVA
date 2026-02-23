package practicamaster;

import java.util.Random;
import java.util.Scanner;

public class MM {

    /*EN ESTE PROYECTO HEMOS UTILIZADO EL CHARACTER SET ISO-8859-1*/
    public static Scanner datos = new Scanner(System.in);
    public static int vidas = 0;
    public static int auxVidas = 0; //<-- HE CREADO ESTA VARIABLE PARA GUARDAR LAS VIDAS DE CADA DIFICULTAD
    //LOS LOGROS
    public static String[] logros = new String[3];
    public static boolean modoDificil = false; //HE CREADO ESTE M?TODO PARA VER SI EL JUGADOR JUEGA EN MODO DIFÌCIL
    public static boolean algunLogro = false;

    public static String Instrucciones(String respuesta) {

        String explicacion = "--------------------------------------------------------------------------------------; "
                + "- Hay una lista de 10 colores: \n"
                + " - {AMARILLO, ROJO ,VERDE ,CELESTE ,BLANCO ,NARANJA ,MARRON ,GRIS ,FUCSIA y TURQUESA}\n"
                + " - De esa lista, el ordenador elegirá 5 colores (que pueden repetirse)\n"
                + " - Tu misión es adivinar los colores que estan en la lista generada por el ordenador en\n"
                + "   el mismo orden en que el la generó.\n"
                + " - Por tanto, tendras dos tipos de aciertos: \n"
                + "        * Acierto total: Has acertado el color y la posición.\n"
                + "        * Acierto parcial: Has adivinado el color, pero no esta en la posición correcta.\n"
                + " - Si logras tener 5 aciertos totales antes de que se te acaben las vidas, ganas.";

        return explicacion;
    }

    public static char[] crearArrayColores() {

        char[] totalColores = {'a', 'v', 'r', 'n', 'c', 'g', 'b', 'm', 'f', 't'};
        Random random = new Random();

        char[] colores = new char[5];

        //RELLENO EL ARRAY CON LETRAS ALEATORIOS (colores)
        for (int x = 0; x < colores.length; x++) {
            colores[x] = totalColores[random.nextInt(colores.length)];
        }

        //TESTEO//
        for (int i = 0; i < colores.length; i++) {
            System.out.print(colores[i] + " ");
        }
        System.out.println("");

        return colores;
    }

    public static char[] crearArrayUsuario() {
        /*Se crea el array del usuario*/
        char[] coloresUsuario = new char[5];
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("Ingresa los colores indicando su inicial, y en el orden que consideras correcto");
        for (int x = 0; x < coloresUsuario.length; x++) {
            System.out.println((x + 1) + "º color:");
            coloresUsuario[x] = datos.next().toLowerCase().charAt(0);
        }
        return coloresUsuario;
    }

    /*Este metodo recibe como parámetros dos arrays de char dónde:
        -El primero(coloresRandom) serán los colores que obtuvimos aleatoriamente en la función crearArrayColores
        -El segundo seran los colores aportados por el usuario en el main
    -Ambos arrays son de igual tamaño (5).
    -Devolvera un array de enteros donde:
        - la posicion 0 sera el nº de veces que el usuario ha acertado un color y su ubicacion
        - La posicion 1 sera el nº de veces que un usuario ha acertado los colores que hay en el array*/
    public static boolean Verificacion(char[] coloresRandom, char[] respuestaUsuario) {
        boolean SalidaJuego = false;
        int aciertoTotal = 0;
        int aciertoParcial = 0;
        boolean[] coloresPc = new boolean[coloresRandom.length];
        boolean[] respuestaUsu = new boolean[respuestaUsuario.length];
        //1er for buscara los aciertos plenos
        for (int x = 0; x < coloresRandom.length; x++) {
            if (coloresRandom[x] == respuestaUsuario[x]) {
                aciertoTotal++;
                coloresPc[x] = true;
                respuestaUsu[x] = true;
            }
        }
        //Segundo for para aciertos parciales
        for (int i = 0; i < coloresRandom.length; i++) {
            if (coloresPc[i] == false) {
                for (int y = 0; y < coloresRandom.length; y++) {
                    if (respuestaUsu[y] == false && coloresRandom[i] == respuestaUsuario[y]) {
                        aciertoParcial++;
                        respuestaUsu[y] = true; //Marca esta posición de la respuesta del usuario como buena
                        break;
                    }
                }
            }
        }

        if (aciertoTotal == 5) {
            System.out.println("¡HAS GANADO!");
            SalidaJuego = true;
            verificarLogro("PRIMERA VICTORIA");

            if (modoDificil) {
                verificarLogro("VICTORIA EN MODO DIFÍCIL");
            }
            if (vidas == auxVidas) {
                //AQU? HE LLAMADO A LA VARIABLE ESTÁTICA QUE HE CREADO ANTERIORMENTE PARA COMPARAR LAS VIDAS, AL NO PERDER NINGUNA, ENTRA Y SALE EL LOGRO "VICTORIA PERFECTA"
                verificarLogro("VICTORIA PERFECTA, ¿CÓMO NO HAS PERDIDO NI UNA VIDA?");
            }
        } else if (vidas == 1) {
            System.out.println("--------------------------------------------------------------------------------------");
            System.out.println("Has acabado tus intentos. ¡Mejor suerte para la próxima!");
            SalidaJuego = true;
        } else {
            System.out.println("Tienes " + aciertoTotal + " aciertos total(es) y " + aciertoParcial
                    + " color(es) de la lista en una posición equivocada");
            System.out.println("--------------------------------------------------------------------------------------");
            vidas--;
        }
        return SalidaJuego;
    }

    //SE CREA ESTE MÉTODO PARA VERIFICAR SI EL LOGRO SE HA OBTENIDO Y NO VOLVER A ESCRIBIRLO
    //EN LA CONSOLA
    public static void verificarLogro(String logroNuevo) {
        for (String logro : logros) {
            if (logro != null && logro.equals(logroNuevo)) {
                return; //SI EL LOGRO YA EXISTE, NO SE AGREGA AL ARRAY 
            }
        }

        //CREAMOS ESTE ARRAY PARA AÑADIR EL LOGRO
        for (int x = 0; x < logros.length; x++) {
            if (logros[x] == null) {
                logros[x] = logroNuevo;
                algunLogro = true;
                return;
            }
        }
    }

    public static void mostrarLogros() {
        //ESTE MÉTODO ENSE?A LOS LOGROS
        boolean logritos = false;
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("Has desbloqueado los siguientes logros: ");
        for (String logro : logros) {
            if (logro != null) {
                System.out.println("- " + logro);
                logritos = true;
                logritos = true;
                algunLogro = true;
            }
        }
        System.out.println("--------------------------------------------------------------------------------------");
    }

    public static void jugadores2(int vidas) {
        //CREAMOS EL CHAR DE COLORES Y LE ASIGNAMOS UNA VARIABLE PARA CADA JUGADOR
        char[] colorRandom1 = crearArrayColores();
        char[] colorRandom2 = crearArrayColores();
        int intento1 = 0;
        int intento2 = 0;
        boolean victoria1 = false;
        boolean victoria2 = false;
        //MIENTRAS EL INTENTO SEA MENOR QUE VIDA ENTRA AL BUCLE:
        while (intento1 < vidas && intento2 < vidas && victoria1 == false && victoria2 == false) {
            //JUGADOR 1
            if (victoria1 == false) {
                System.out.println("JUGADOR 1:");
                char[] coloresJ1 = crearArrayUsuario();
                victoria1 = Verificacion(colorRandom1, coloresJ1);
                if (victoria1) {
                    System.out.println("¡El jugador 1 ha ganado!");
                    break;
                } else {
                    intento1++;
                    System.out.println("Al jugador 1 le quedan: " + (vidas - intento1) + " vidas");
                }
            }

            //JUGADOR 2
            if (victoria2 == false) {
                System.out.println("JUGADOR 2:");
                char[] coloresJ2 = crearArrayUsuario();
                victoria2 = Verificacion(colorRandom2, coloresJ2);
                if (victoria2) {
                    System.out.println("¡El jugador 2 ha ganado!");
                    break;
                } else {
                    intento2++;
                    System.out.println("Al jugador 2 le quedan: " + (vidas - intento2) + " vidas");
                }
            }
        }
        if (!victoria1 && !victoria2) {
            System.out.println("Ambos jugadores han perdido quedando en un... ¡¡EMPATE!!");
        }
    }

    public static void main(String[] args) {
        String repeticion = " ";
        System.out.println("¡Bienvenido a MasterMind!\n"
                + "Un juego sencillo y divertido para trabajar la lógica.");
        String respuesta;
        System.out.println("¿Te gustaría que te explicásemos la dinámica del juego?: Si / No:");
        do {
            respuesta = datos.next().toLowerCase();
            if ("si".equals(respuesta)) {
                System.out.println(Instrucciones(respuesta));
            } else if ("no".equals(respuesta)) {
                System.out.println("¡Empecemos!");
            } else {
                System.out.println("Ingresa una respuesta valida: Si / No");

            }
        } while (!"si".equals(respuesta) && !"no".equals(respuesta));
        do {
            System.out.println("--------------------------------------------------------------------------------------");
            char dificultad;
            boolean multiplayer;
            do {
                System.out.println("Elige una dificultad\n"
                        + "1.- Fácil(10 vidas)\n"
                        + "2.- Normal(5 vidas)\n"
                        + "3.- Difícil(3 vidas)\n"
                        + "4.- Dos jugadores (3 vidas)");
                dificultad = datos.next().charAt(0);
                multiplayer = false; //HE CREADO ESTE BOOLEAN PARA INDICAR SI SE ESTÁ EJCUTANDO O NO EL MULTI
                switch (dificultad) {
                    case '1' -> {
                        auxVidas = vidas = 10;
                        modoDificil = false;//HEMOS AGREGADO EL modoDificil EN CADA UNO DE LOS CASE PARA REINICIARLA PORQUE AL PERDER UNA PARTIDA
                        //Y ELEGIR UNA DIFICULTAD DIFERENTE Y GANARLA, NOS SAL?A EL LOGRO DE "VICTORIA EN MODO DIFICIL"
                        //YA QUE LA VARIABLE QUEDABA EN TRUE. 
                    }
                    case '2' -> {
                        auxVidas = vidas = 5;
                        modoDificil = false;
                    }
                    case '3' -> {
                        auxVidas = vidas = 3;
                        modoDificil = true;
                    }
                    case '4' -> {
                        multiplayer = true; //AL ELEGIR LA OPCIÓN 4, LO PASO A TRUE Y ENTRA A LA FUNCIÓN
                        jugadores2(3);
                        modoDificil = false;
                    }
                    default -> {
                        System.out.println("Introduce una opción válida");
                        System.out.println("--------------------------------------------------------------------------------------");
                    }
                }
            } while (dificultad != '1' && dificultad != '2' && dificultad != '3' && dificultad != '4');

            if (!multiplayer) {
                System.out.println("--------------------------------------------------------------------------------------");
                //ESTE C?DIGO SOLO SE EJECUTA MIENTRAS QUE NO EST? EL MODO 2 JUGADORES ACTIVO
                //DE ESTA FORMA, AL TERMINAR LA PARTIDA DE DOS JUGADORES, NO ME PIDE NUEVAMENTE
                //QUE ESCRIBA LOS COLORES
                char[] salidaColores = crearArrayColores();
                boolean salida;
                do {
                    char[] salidaUsuario = crearArrayUsuario(); //PIDE AL USUARIO QUE ME UN NUEVO ARRAY DE COLORES
                    salida = Verificacion(salidaColores, salidaUsuario); //MIENTRAS EL RETORNO DE LA FUNCION SEA DISTINTO DE TRUE, EL BUCLE SIGUE                 
                } while (!salida);
            }
            System.out.println("--------------------------------------------------------------------------------------");
            System.out.println("¿Te apetece jugar otra partida? Si / No");
            do {
                repeticion = datos.next().toLowerCase();
                if (!"si".equals(repeticion) && !"no".equals(repeticion)) {
                    System.out.println("Ingresa una respuesta valida");
                }
            } while (!"si".equals(repeticion) && !"no".equals(repeticion));
        } while (repeticion.equalsIgnoreCase("si"));
        if (algunLogro == false) {
            System.out.println("No has desbloqueado ningun logro... ¡Siguelo intentando!");
        } else {
            mostrarLogros();
        }
        System.out.println("¡Muchas gracias por jugar a MasterMind!");
    }
}
