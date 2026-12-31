package com.gabriel.orm.presentation;

/**
 * Constantes ANSI para estilização de texto e limpeza de tela no terminal.
 */
public final class Ansi {

    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String DIM = "\u001B[2m";

    public static final String CYAN = "\u001B[36m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";
    public static final String GRAY = "\u001B[90m";
    public static final String WHITE = "\u001B[97m";

    private static final String CLEAR_SCREEN = "\u001B[H\u001B[2J";

    private Ansi() {
    }

    public static String aplicar(String texto, String... estilos) {
        if (texto == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String estilo : estilos) {
            sb.append(estilo);
        }
        sb.append(texto).append(RESET);
        return sb.toString();
    }

    public static String removerCodigos(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replaceAll("\u001B\\[[;\\d]*m", "");
    }

    public static void limparTela() {
        System.out.print(CLEAR_SCREEN);
        System.out.flush();
    }
}
