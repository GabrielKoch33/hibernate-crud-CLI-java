package com.gabriel.orm.presentation;

import java.util.List;

/**
 * Renderizador de tabelas Unicode com suporte a carregamento paginado sob demanda.
 */
public final class TabelaPaginada {

    public static final int TAMANHO_PAGINA_PADRAO = 10;
    private static final int LARGURA_MAXIMA_COLUNA = 32;

    /**
     * Resultado de uma página carregada sob demanda (compatível com setFirstResult/setMaxResults da JPA).
     */
    public record Pagina(List<String[]> linhas, long totalRegistros) {
    }

    /**
     * Função de carregamento sob demanda por página (base 0).
     */
    @FunctionalInterface
    public interface CarregadorPagina {
        Pagina carregar(int numeroPagina, int tamanhoPagina);
    }

    private TabelaPaginada() {
    }

    public static void exibir(ConsoleIO io, String[] cabecalhos, List<String[]> linhas) {
        if (linhas == null || linhas.isEmpty()) {
            io.info("Nenhum registro encontrado.");
            return;
        }

        int colunas = cabecalhos.length;
        int[] larguras = calcularLarguras(cabecalhos, linhas, colunas);

        System.out.println(Ansi.aplicar(linhaHorizontal("┌", "┬", "┐", larguras), Ansi.GRAY));
        System.out.println(formatarLinha(cabecalhos, cabecalhos, larguras, true));
        System.out.println(Ansi.aplicar(linhaHorizontal("├", "┼", "┤", larguras), Ansi.GRAY));
        for (String[] linha : linhas) {
            System.out.println(formatarLinha(cabecalhos, linha, larguras, false));
        }
        System.out.println(Ansi.aplicar(linhaHorizontal("└", "┴", "┘", larguras), Ansi.GRAY));
    }

    public static void exibirPaginado(
            ConsoleIO io,
            String titulo,
            String[] cabecalhos,
            CarregadorPagina carregador
    ) {
        exibirPaginado(io, titulo, cabecalhos, TAMANHO_PAGINA_PADRAO, carregador);
    }

    public static void exibirPaginado(
            ConsoleIO io,
            String titulo,
            String[] cabecalhos,
            int tamanhoPagina,
            CarregadorPagina carregador
    ) {
        int paginaAtual = 0;

        while (true) {
            Pagina pagina = carregador.carregar(paginaAtual, tamanhoPagina);
            long totalRegistros = Math.max(0, pagina.totalRegistros());
            int totalPaginas = Math.max(1, (int) Math.ceil((double) totalRegistros / tamanhoPagina));

            if (paginaAtual >= totalPaginas) {
                paginaAtual = totalPaginas - 1;
                pagina = carregador.carregar(paginaAtual, tamanhoPagina);
            }

            io.limparTela();
            io.exibirCabecalho(
                    titulo,
                    String.format("Página %d de %d  •  Total: %d registro(s)",
                            paginaAtual + 1, totalPaginas, totalRegistros)
            );

            exibir(io, cabecalhos, pagina.linhas());
            System.out.println();

            boolean temProxima = paginaAtual + 1 < totalPaginas;
            boolean temAnterior = paginaAtual > 0;

            if (temProxima) {
                io.exibirOpcao(1, "Próxima página");
            } else {
                System.out.println(Ansi.aplicar(" [1] Próxima página (indisponível)", Ansi.DIM, Ansi.GRAY));
            }

            if (temAnterior) {
                io.exibirOpcao(2, "Página anterior");
            } else {
                System.out.println(Ansi.aplicar(" [2] Página anterior (indisponível)", Ansi.DIM, Ansi.GRAY));
            }

            io.exibirOpcaoSaida(0, "Voltar");

            int opcao = io.lerOpcao(0, 2);
            switch (opcao) {
                case 1 -> {
                    if (temProxima) {
                        paginaAtual++;
                    } else {
                        io.aviso("Você já está na última página.");
                        io.pausar();
                    }
                }
                case 2 -> {
                    if (temAnterior) {
                        paginaAtual--;
                    } else {
                        io.aviso("Você já está na primeira página.");
                        io.pausar();
                    }
                }
                case 0 -> {
                    return;
                }
            }
        }
    }

    private static int[] calcularLarguras(String[] cabecalhos, List<String[]> linhas, int colunas) {
        int[] larguras = new int[colunas];
        for (int i = 0; i < colunas; i++) {
            larguras[i] = Math.min(LARGURA_MAXIMA_COLUNA, tamanhoVisivel(cabecalhos[i]));
        }
        for (String[] linha : linhas) {
            for (int i = 0; i < colunas && i < linha.length; i++) {
                int len = Math.min(LARGURA_MAXIMA_COLUNA, tamanhoVisivel(linha[i]));
                if (len > larguras[i]) {
                    larguras[i] = len;
                }
            }
        }
        return larguras;
    }

    private static String linhaHorizontal(String esquerda, String meio, String direita, int[] larguras) {
        StringBuilder sb = new StringBuilder(esquerda);
        for (int i = 0; i < larguras.length; i++) {
            sb.append("─".repeat(larguras[i] + 2));
            sb.append(i < larguras.length - 1 ? meio : direita);
        }
        return sb.toString();
    }

    private static String formatarLinha(String[] cabecalhos, String[] valores, int[] larguras, boolean cabecalho) {
        StringBuilder sb = new StringBuilder();
        sb.append(Ansi.aplicar("│", Ansi.GRAY));
        for (int i = 0; i < larguras.length; i++) {
            String bruto = (i < valores.length && valores[i] != null) ? valores[i] : "";
            String celula = cabecalho
                    ? Ansi.aplicar(truncarEPreencher(bruto, larguras[i]), Ansi.BOLD, Ansi.CYAN)
                    : formatarCelula(cabecalhos[i], bruto, larguras[i]);
            sb.append(" ").append(celula).append(" ").append(Ansi.aplicar("│", Ansi.GRAY));
        }
        return sb.toString();
    }

    private static int tamanhoVisivel(String texto) {
        return Ansi.removerCodigos(texto).length();
    }

    private static String truncarEPreencher(String texto, int largura) {
        String limpo = Ansi.removerCodigos(texto);
        if (limpo.length() > largura) {
            limpo = limpo.substring(0, Math.max(0, largura - 1)) + "…";
        }
        return limpo + " ".repeat(largura - limpo.length());
    }

    /**
     * Ajusta a célula à largura da coluna e aplica a cor. Cores já presentes no valor são mantidas;
     * caso contrário, a cor é escolhida pelo nome da coluna.
     */
    private static String formatarCelula(String coluna, String valor, int largura) {
        int visivel = tamanhoVisivel(valor);
        boolean jaColorido = !Ansi.removerCodigos(valor).equals(valor);
        if (jaColorido && visivel <= largura) {
            return valor + " ".repeat(largura - visivel);
        }

        String ajustado = truncarEPreencher(valor, largura);
        String cor = corPara(coluna, Ansi.removerCodigos(valor).trim());
        return cor == null ? ajustado : Ansi.aplicar(ajustado, cor);
    }

    private static String corPara(String coluna, String valor) {
        if (coluna.startsWith("ID")) {
            return Ansi.GRAY;
        }
        return switch (coluna) {
            case "Status" -> valor.equalsIgnoreCase("Ativa") ? Ansi.GREEN : Ansi.GRAY;
            case "Variação" -> {
                if (valor.startsWith("+")) {
                    yield Ansi.GREEN;
                }
                // "-" sozinho significa sem comparação
                yield valor.startsWith("-") && valor.length() > 1 ? Ansi.RED : Ansi.GRAY;
            }
            case "Carga (kg)" -> Ansi.YELLOW;
            default -> null;
        };
    }
}
