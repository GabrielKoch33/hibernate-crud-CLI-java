package com.gabriel.orm.presentation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Utilitário centralizado para entrada e saída formatada no terminal.
 */
public final class ConsoleIO {

    public static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final int LARGURA_CABECALHO = 58;

    private final Scanner scanner;

    public ConsoleIO(Scanner scanner) {
        this.scanner = scanner;
    }

    public void limparTela() {
        Ansi.limparTela();
    }

    public void exibirCabecalho(String titulo) {
        exibirCabecalho(titulo, null);
    }

    public void exibirCabecalho(String titulo, String subtitulo) {
        String linha = "═".repeat(LARGURA_CABECALHO);
        System.out.println(Ansi.aplicar("╔" + linha + "╗", Ansi.CYAN));
        System.out.println(Ansi.aplicar("║ ", Ansi.CYAN)
                + Ansi.aplicar(ajustarLargura(titulo, LARGURA_CABECALHO - 2), Ansi.BOLD, Ansi.WHITE)
                + Ansi.aplicar(" ║", Ansi.CYAN));
        if (subtitulo != null && !subtitulo.isBlank()) {
            System.out.println(Ansi.aplicar("║ ", Ansi.CYAN)
                    + Ansi.aplicar(ajustarLargura(subtitulo, LARGURA_CABECALHO - 2), Ansi.GRAY)
                    + Ansi.aplicar(" ║", Ansi.CYAN));
        }
        System.out.println(Ansi.aplicar("╚" + linha + "╝", Ansi.CYAN));
        System.out.println();
    }

    public void exibirSecao(String titulo) {
        System.out.println();
        System.out.println(Ansi.aplicar("── " + titulo + " ", Ansi.BLUE, Ansi.BOLD)
                + Ansi.aplicar("─".repeat(Math.max(4, LARGURA_CABECALHO - titulo.length() - 2)), Ansi.BLUE));
    }

    public void exibirOpcao(int numero, String descricao) {
        String num = Ansi.aplicar(String.format(" [%d] ", numero), Ansi.BOLD, Ansi.CYAN);
        System.out.println(num + descricao);
    }

    public void exibirOpcaoSaida(int numero, String descricao) {
        String num = Ansi.aplicar(String.format(" [%d] ", numero), Ansi.BOLD, Ansi.RED);
        System.out.println(num + Ansi.aplicar(descricao, Ansi.GRAY));
    }

    public void exibirSeparador() {
        System.out.println(Ansi.aplicar("─".repeat(LARGURA_CABECALHO + 2), Ansi.GRAY));
    }

    public void sucesso(String mensagem) {
        System.out.println(Ansi.aplicar("✔ " + mensagem, Ansi.GREEN, Ansi.BOLD));
    }

    public void aviso(String mensagem) {
        System.out.println(Ansi.aplicar("⚠ " + mensagem, Ansi.YELLOW, Ansi.BOLD));
    }

    public void erro(String mensagem) {
        System.out.println(Ansi.aplicar("✖ " + mensagem, Ansi.RED, Ansi.BOLD));
    }

    public void info(String mensagem) {
        System.out.println(Ansi.aplicar("ℹ " + mensagem, Ansi.CYAN));
    }

    public void naoImplementado(String funcionalidade, String serviceAlvo) {
        System.out.println();
        aviso("'" + funcionalidade + "' ainda não está conectada ao " + serviceAlvo + ".");
        pausar();
    }

    public void pausar() {
        System.out.println();
        System.out.print(Ansi.aplicar("Pressione ENTER para continuar...", Ansi.GRAY));
        lerLinhaBruta();
    }

    public int lerOpcao(int min, int max) {
        while (true) {
            System.out.print(Ansi.aplicar("\nEscolha uma opção: ", Ansi.BOLD));
            String entrada = lerLinhaBruta().trim();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                erro("Digite um número entre " + min + " e " + max + ".");
            } catch (NumberFormatException e) {
                erro("Opção inválida. Digite apenas números.");
            }
        }
    }

    public String lerTextoObrigatorio(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String entrada = lerLinhaBruta().trim();
            if (!entrada.isBlank()) {
                return entrada;
            }
            erro("Este campo é obrigatório.");
        }
    }

    public String lerTextoOpcional(String prompt) {
        System.out.print(prompt + Ansi.aplicar(" (Enter para pular): ", Ansi.GRAY));
        String entrada = lerLinhaBruta().trim();
        return entrada.isBlank() ? null : entrada;
    }

    public String lerEmail(String prompt) {
        while (true) {
            String email = lerTextoObrigatorio(prompt);
            if (email.contains("@") && email.contains(".")) {
                return email;
            }
            erro("Informe um e-mail válido.");
        }
    }

    public String lerSenha(String prompt) {
        while (true) {
            String senha = lerTextoObrigatorio(prompt + " (mín. 8 caracteres)");
            if (senha.length() >= 8) {
                return senha;
            }
            erro("A senha deve ter pelo menos 8 caracteres.");
        }
    }

    public Long lerLong(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String entrada = lerLinhaBruta().trim();
            try {
                return Long.parseLong(entrada);
            } catch (NumberFormatException e) {
                erro("Digite um número inteiro válido.");
            }
        }
    }

    public Long lerLongOpcional(String prompt) {
        while (true) {
            System.out.print(prompt + Ansi.aplicar(" (Enter para pular): ", Ansi.GRAY));
            String entrada = lerLinhaBruta().trim();
            if (entrada.isBlank()) {
                return null;
            }
            try {
                return Long.parseLong(entrada);
            } catch (NumberFormatException e) {
                erro("Digite um número inteiro válido ou pressione Enter.");
            }
        }
    }

    public short lerShort(String prompt, short min, short max) {
        while (true) {
            System.out.print(prompt + " (" + min + "-" + max + "): ");
            String entrada = lerLinhaBruta().trim();
            try {
                short valor = Short.parseShort(entrada);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                erro("Informe um valor entre " + min + " e " + max + ".");
            } catch (NumberFormatException e) {
                erro("Digite um número inteiro válido.");
            }
        }
    }

    public Short lerShortOpcional(String prompt, short min, short max) {
        while (true) {
            System.out.print(prompt + " (" + min + "-" + max + ")"
                    + Ansi.aplicar(" (Enter para manter): ", Ansi.GRAY));
            String entrada = lerLinhaBruta().trim();
            if (entrada.isBlank()) {
                return null;
            }
            try {
                short valor = Short.parseShort(entrada);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                erro("Informe um valor entre " + min + " e " + max + ".");
            } catch (NumberFormatException e) {
                erro("Digite um número inteiro válido ou pressione Enter.");
            }
        }
    }

    public BigDecimal lerBigDecimal(String prompt) {
        while (true) {
            System.out.print(prompt + Ansi.aplicar(" (ex.: 42.50): ", Ansi.GRAY));
            String entrada = lerLinhaBruta().trim().replace(",", ".");
            try {
                BigDecimal valor = new BigDecimal(entrada);
                if (valor.signum() < 0) {
                    erro("O valor não pode ser negativo.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                erro("Digite um valor numérico válido.");
            }
        }
    }

    public LocalDate lerData(String prompt) {
        while (true) {
            System.out.print(prompt + Ansi.aplicar(" (dd/MM/yyyy): ", Ansi.GRAY));
            String entrada = lerLinhaBruta().trim();
            try {
                return LocalDate.parse(entrada, FORMATO_DATA);
            } catch (DateTimeParseException e) {
                erro("Data inválida. Use o formato dd/MM/yyyy.");
            }
        }
    }

    public LocalDate lerDataOpcional(String prompt, LocalDate padrao) {
        while (true) {
            System.out.print(prompt + Ansi.aplicar(" (dd/MM/yyyy, Enter = "
                    + padrao.format(FORMATO_DATA) + "): ", Ansi.GRAY));
            String entrada = lerLinhaBruta().trim();
            if (entrada.isBlank()) {
                return padrao;
            }
            try {
                return LocalDate.parse(entrada, FORMATO_DATA);
            } catch (DateTimeParseException e) {
                erro("Data inválida. Use o formato dd/MM/yyyy.");
            }
        }
    }

    public boolean confirmar(String prompt) {
        while (true) {
            System.out.print(Ansi.aplicar(prompt + " [1-Sim / 2-Não]: ", Ansi.YELLOW));
            String entrada = lerLinhaBruta().trim();
            if ("1".equals(entrada)) {
                return true;
            }
            if ("2".equals(entrada)) {
                return false;
            }
            erro("Digite 1 para Sim ou 2 para Não.");
        }
    }

    private String lerLinhaBruta() {
        try {
            return scanner.nextLine();
        } catch (NoSuchElementException e) {
            System.out.println();
            System.exit(0);
            return "";
        }
    }

    private String ajustarLargura(String texto, int largura) {
        String limpo = Ansi.removerCodigos(texto);
        if (limpo.length() > largura) {
            return limpo.substring(0, Math.max(0, largura - 1)) + "…";
        }
        return limpo + " ".repeat(largura - limpo.length());
    }
}
