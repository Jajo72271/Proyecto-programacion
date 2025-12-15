/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto.programacion;

import java.util.*;

/**
 *
 * @author JARET DOMINGUEZ
 */
public class ProyectoProgramacion {

  static final int Filas = 6; 
  static final int Columnas = 7;
  static final char Usuario = 'X';
  static final char Computadora ='O';
  static final char Vacio = ' ';
  static final char JUGADOR1 = 'X';
static final char JUGADOR2 = 'O';
  static Scanner leer = new Scanner(System.in);
    public static void main(String[] args) {
      

        int modoJuego;
        int menu;
        boolean salirPrograma = false;
        boolean salirMenuDificultad;

        do {

            System.out.println(" CONECTA 4 ");
            System.out.println("1) Un jugador");
            System.out.println("2) Dos jugadores");
            System.out.println("0) Salir");
            System.out.print("Seleccione una opcion: ");
            modoJuego = leer.nextInt();
            switch (modoJuego) {
                case 1:
                    salirMenuDificultad = false;
                    do {
                        System.out.println("CONECTA 4 - UN JUGADOR");
                        System.out.println("1) Modo Facil");
                        System.out.println("2) Modo Dificil");
                        System.out.println("0) Volver");
                        System.out.print("Seleccione una opcion: ");
                        menu = leer.nextInt();
                        switch (menu) {
                            
                            case 1:
                                System.out.println("Modo Facil");
                                 jugarConecta4(false);
                                break;
                               
                                
                            case 2:
                                System.out.println("Modo Dificil");
                                 jugarConecta4(true);
                                break;
                                
                                
                            case 0:
                                System.out.println("Saliendo");
                                salirMenuDificultad = true;
                                break;
                                
                                
                            default:
                                System.out.println("Opcion invalida");
                                
                                
                        }
                    } while (!salirMenuDificultad);
                    break;
                    
                case 2:
                    System.out.println("Modo dos jugadores");
                    modoDosJugadores();
                    
                    break;
                    
                    
                case 0:
                    System.out.println("Juego cerrado");
                    salirPrograma = true;
                    break;
                    
                    
                default:
                    System.out.println("Opcion invalida");
                    
            }
            System.out.println();
        } while (!salirPrograma);
        
        leer.close();
    }
    
        static void jugarConecta4(boolean modoDificil) {

        char[][] tablero = new char[Filas][Columnas];
        inicializarTablero(tablero);

        boolean turnoJugador = true;
        boolean fin = false;

        while (!fin) {

            imprimirTablero(tablero);

            if (turnoJugador) {
                System.out.print("Jugador, elija columna (0-6): ");
                int col = leer.nextInt();

                if (!columnaValida(tablero, col)) {
                    System.out.println("Columna invalida");
                    continue;
                }

                ponerFicha(tablero, col, Usuario);

                if (verificarVictoria(tablero, Usuario)) {
                    imprimirTablero(tablero);
                    System.out.println("¡GANASTE!");
                    fin = true;
                }

            } else {
                int ColComputadora;

                if (modoDificil) {
                    ColComputadora = movimientoIADificil(tablero);
                } else {
                    ColComputadora = movimientoIAFacil(tablero);
                }
                ponerFicha(tablero, ColComputadora, Computadora);
                System.out.println("Computadora juega en columna: " + ColComputadora);

                if (verificarVictoria(tablero, Computadora)) {
                    imprimirTablero(tablero);
                    System.out.println("La Computadora gana");
                    fin = true;
                }
            }

            if (tableroLleno(tablero)) {
                imprimirTablero(tablero);
                System.out.println("Empate");
                fin = true;
            }

            turnoJugador = !turnoJugador;
        }
    }
   static int movimientoIAFacil(char[][] tablero) {
        for (int col = 0; col < Columnas; col++)
            if (columnaValida(tablero, col))
                return col;
        return 0;
    }
       static int movimientoIADificil(char[][] tablero) {

        int mejorColumna = -1;
        int mejorValor = Integer.MIN_VALUE;

        for (int col = 0; col < Columnas; col++) {

            if (columnaValida(tablero, col)) {

                int fila = obtenerFilaLibre(tablero, col);
                tablero[fila][col] = Computadora;

                int valor = minimax(tablero, 3, false);

                tablero[fila][col] = Vacio;

                if (valor > mejorValor) {
                    mejorValor = valor;
                    mejorColumna = col;
                }
            }
        }
        return mejorColumna;
    }

        static int minimax(char[][] tablero, int profundidad, boolean turnoComputadora) {

        if (verificarVictoria(tablero, Computadora))
            return 100;
        if (verificarVictoria(tablero, Usuario))
            return -100;
        if (profundidad == 0)
            return 0;

        if (turnoComputadora)
            return maximizar(tablero, profundidad);
        else
            return minimizar(tablero, profundidad);
    }

    static int maximizar(char[][] tablero, int profundidad) {

        int mejor = Integer.MIN_VALUE;

        for (int col = 0; col < Columnas; col++) {

            if (columnaValida(tablero, col)) {

                int fila = obtenerFilaLibre(tablero, col);
                tablero[fila][col] = Computadora;

                int valor = minimax(tablero, profundidad - 1, false);

                tablero[fila][col] = Vacio;
                mejor = Math.max(mejor, valor);
            }
        }
        return mejor;
    }
    static int minimizar(char[][] tablero, int profundidad) {

        int peor = Integer.MAX_VALUE;

        for (int col = 0; col < Columnas; col++) {

            if (columnaValida(tablero, col)) {

                int fila = obtenerFilaLibre(tablero, col);
                tablero[fila][col] = Usuario;

                int valor = minimax(tablero, profundidad - 1, true);

                tablero[fila][col] = Vacio;
                peor = Math.min(peor, valor);
            }
        }
        return peor;
    }
      static void inicializarTablero(char[][] tablero) {
        for (int f = 0; f < Filas; f++)
            for (int c = 0; c < Columnas; c++)
                tablero[f][c] = Vacio;
    }

    static boolean columnaValida(char[][] tablero, int col) {
        return col >= 0 && col < Columnas && tablero[0][col] == Vacio;
    }

    static int obtenerFilaLibre(char[][] tablero, int col) {
        for (int ficha = Filas - 1; ficha >= 0; ficha--)
            if (tablero[ficha][col] == Vacio)
                return ficha;
        return -1;
    }

    static void ponerFicha(char[][] tablero, int col, char ficha) {
        int fila = obtenerFilaLibre(tablero, col);
        if (fila != -1)
            tablero[fila][col] = ficha;
    }

    static boolean tableroLleno(char[][] tablero) {
        for (int c = 0; c < Columnas; c++)
            if (tablero[0][c] == Vacio)
                return false;
        return true;
    }
   static void imprimirTablero(char[][] tablero) {

        System.out.println();
        for (int i = 0; i < Filas; i++) {
            for (int j = 0; j < Columnas; j++)
                System.out.print("| " + tablero[i][j] + " ");
            System.out.println("|");
        }

        System.out.println("-----------------------------");
        System.out.println("  0   1   2   3   4   5   6 ");
        System.out.println();
    }
       static boolean verificarVictoria(char[][] tablero, char ficha) {

       
        for (int i = 0; i < Filas; i++)
            for (int j = 0; j < Columnas - 3; j++)
                if (tablero[i][j] == ficha && tablero[i][j + 1] == ficha &&
                    tablero[i][j + 2] == ficha && tablero[i][j + 3] == ficha)
                    return true;

        
        for (int j = 0; j < Columnas; j++)
            for (int i = 0; i < Filas - 3; i++)
                if (tablero[i][j] == ficha && tablero[i + 1][j] == ficha &&
                    tablero[i + 2][j] == ficha && tablero[i + 3][j] == ficha)
                    return true;

        return false;
    }
 static void modoDosJugadores() {

    char[][] tablero = crearTablero();
    char jugadorActual = JUGADOR1;
    boolean jugando = true;

    while (jugando) {

        imprimirTablero(tablero);
        System.out.println("Turno del jugador: " + jugadorActual);
        System.out.print("Elige una columna (0-6): ");
        int col = leer.nextInt();

        if (!columnaValida(tablero, col)) {
            System.out.println("Columna invalida, intenta otra.");
            continue;
        }

        ponerFicha(tablero, col, jugadorActual);

        
        if (Ganador2Jugadores(tablero, jugadorActual)) {
            imprimirTablero(tablero);
            System.out.println("¡EL JUGADOR " + jugadorActual + " GANA!");
            jugando = false;
            break;
        }

        
        if (tableroLleno(tablero)) {
            imprimirTablero(tablero);
            System.out.println("EMPATE");
            jugando = false;
                break;
            }

            
            if (jugadorActual == JUGADOR1) {
                jugadorActual = JUGADOR2;
            } else {
                jugadorActual = JUGADOR1;
            }
        }
    }

    static char[][] crearTablero() {
        char[][] tablero = new char[Filas][Columnas];
        for (int i = 0; i < Filas; i++) {
            for (int j = 0; j < Columnas; j++) {
                tablero[i][j] = Vacio;
            }
        }
        return tablero;
    }

    static boolean Ganador2Jugadores(char[][] tablero, char ficha) {
        for (int fila = 0; fila < Filas; fila++) {
            int contador = 0;

            for (int col = 0; col < Columnas; col++) {
                if (tablero[fila][col] == ficha) {
                    contador++;
                    if (contador == 4) {
                        return true;
                    }
                } else {
                    contador = 0;
                }
            }
        }

      
        for (int col = 0; col < Columnas; col++) {
            int contador = 0;

            for (int fila = 0; fila < Filas; fila++) {
                if (tablero[fila][col] == ficha) {
                    contador++;
                    if (contador == 4) {
                        return true;
                    }
                } else {
                    contador = 0;
                }
            }
        }

        return false;

            }
   }

