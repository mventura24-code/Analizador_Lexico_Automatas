package com.mv.analizadorlexico;

import java.io.*;
import java_cup.runtime.Symbol;

public class Main {
    public static int erroresLexicos = 0;
    public static void main(String[] args) {
        
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (java.io.UnsupportedEncodingException e) {
            System.err.println("No se pudo establecer la codificación UTF-8: " + e.getMessage());
        }

        int funciones = 0;
        int parametrosValidos = 0;
        int parametrosInvalidos = 0;
        int asignacionesValidas = 0;
        int asignacionesInvalidas = 0;
        int ifValidos = 0;
        int ifInvalidos = 0;
        int doValidos = 0;
        int doInvalidos = 0;
        int condicionesValidas = 0;
        int condicionesInvalidas = 0;
        
        try {
            Reader reader = new BufferedReader(new InputStreamReader(new FileInputStream("src/main/resources/prueba 6.txt"), "UTF-8"));

            // Instancia del analizador léxico
            Lexer lexer = new Lexer(reader);
            Symbol token;

    System.out.println("\n=== Análisis Léxico ===");

    try {
        System.setErr(new PrintStream(System.err, true, "UTF-8")); // Solo una vez
        
        while ((token = lexer.next_token()).sym != sym.EOF) {
            if (token.sym == sym.ERROR) {
                erroresLexicos++;
                System.err.println("Error léxico en línea " + token.left + ": " + token.value);
            } else {
            // Conteo por tipo de token (sin imprimir cada uno)
                switch (token.sym) {
                    case sym.FUNCION: funciones++; break;
                    case sym.PARAMETROS:
                    case sym.FIN_PARAMETROS:
                        break;
                    case sym.ID:
                    case sym.NUM:
                        parametrosValidos++; break;
                    case sym.IF: ifValidos++; break;
                    case sym.DO: doValidos++; break;
                    case sym.CONDICION: condicionesValidas++; break;
                }
            }
        }
        } catch (Exception e) {
        System.err.println("Error durante el análisis léxico: " + e.getMessage());
    }

        // Mensaje final
        if (erroresLexicos == 0) {
            System.out.println("No se encontraron errores léxicos.");
        } else {
            System.out.println("Errores léxicos: " + erroresLexicos);
}

            // === Análisis Sintáctico ===
            reader = new BufferedReader(new InputStreamReader(new FileInputStream("src/main/resources/prueba 6.txt"), "UTF-8"));
            Lexer lexerSintactico = new Lexer(reader);
            Parser parser = new Parser(lexerSintactico);
            

        System.out.println("\n=== Análisis Sintáctico ===");

        try {
            parser.parse(); // Ejecuta el análisis sintáctico
        } catch (Exception e) {
            System.err.println("Error al analizar el archivo: " + e.getMessage());
        }   

        int errores = Parser.getErroresSintacticos();

        if (errores == 0) {
            System.out.println("No se encontraron errores sintácticos.");
        } else {
            System.out.println("Errores sintácticos: " + errores);
}

            // === Reporte de Validación ===
            System.out.println("\n--- REPORTE DE VALIDACIÓN ---");
            System.out.println("Funciones: " + funciones);
            System.out.println("Parámetros válidos: " + Parser.parametrosValidos);
            System.out.println("Parámetros inválidos: " + Parser.parametrosInvalidos);
            System.out.println("Asignaciones válidas: " + Parser.asignacionesValidas);
            System.out.println("Asignaciones inválidas: " + Parser.asignacionesInvalidas);
            System.out.println("If válidos: " + ifValidos);
            System.out.println("If inválidos: " + ifInvalidos);
            System.out.println("Do válidos: " + doValidos);
            System.out.println("Do inválidos: " + doInvalidos);
            System.out.println("Condiciones válidas: " + condicionesValidas);
            System.out.println("Condiciones inválidas: " + condicionesInvalidas);
            System.out.println("Errores léxicos: " + erroresLexicos);
            System.out.println("Errores sintácticos: " + Parser.getErroresSintacticos());
            System.out.println("--------------------------------");
            
        } catch (Exception e) {
            System.err.println("Error al analizar el archivo: " + e.getMessage());
        }
    }
}