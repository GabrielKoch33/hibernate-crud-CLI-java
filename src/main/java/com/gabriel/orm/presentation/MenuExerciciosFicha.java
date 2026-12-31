package com.gabriel.orm.presentation;

import java.util.List;

/**
 * Submenu de consulta e edição dos exercícios da ficha ativa.
 */
public class MenuExerciciosFicha {

    private final ConsoleIO io;
    private final SessaoUsuario sessao;

    public MenuExerciciosFicha(ConsoleIO io, SessaoUsuario sessao) {
        this.io = io;
        this.sessao = sessao;
    }

    public void exibir() {
        while (sessao.estaLogado()) {
            io.limparTela();
            io.exibirCabecalho("EXERCÍCIOS DA FICHA ATUAL", "Aluno: " + sessao.getDescricaoUsuario());

            io.exibirOpcao(1, "Ver exercícios da ficha");
            io.exibirOpcao(2, "Vincular exercício");
            io.exibirOpcao(3, "Alterar exercício vinculado");
            io.exibirOpcao(4, "Desvincular exercício");
            io.exibirOpcaoSaida(0, "Voltar");

            int opcao = io.lerOpcao(0, 4);
            switch (opcao) {
                case 1 -> listar();
                case 2 -> vincularExercicio();
                case 3 -> alterarExercicio();
                case 4 -> desvincularExercicio();
                case 0 -> {
                    return;
                }
            }
        }
    }

    /** Também usado pela opção "Ver ficha atual" do menu de fichas. */
    void listar() {
        String[] cabecalhos = {"ID Vínc.", "Treino", "Ordem", "Exercício", "Músculo", "Séries", "Reps", "Descanso (s)"};
        TabelaPaginada.exibirPaginado(io, "FICHA ATUAL", cabecalhos, (pagina, tamanho) -> {
            // TODO: buscar exercícios da ficha ativa (ordenados por treino e ordem) via FichaService
            return new TabelaPaginada.Pagina(List.of(), 0);
        });
    }

    private void alterarExercicio() {
        io.limparTela();
        io.exibirCabecalho("ALTERAR EXERCÍCIO VINCULADO", "Pressione Enter para manter o valor atual");

        Long vinculoId = io.lerLong("ID do vínculo (coluna ID Vínc.)");
        Long exercicioId = io.lerLongOpcional("Trocar pelo exercício de ID");
        String treino = io.lerTextoOpcional("Identificador do treino (ex.: A, B, C)");
        if (treino != null) {
            treino = treino.toUpperCase();
        }
        Short ordem = io.lerShortOpcional("Ordem do exercício", (short) 1, (short) 99);
        Short series = io.lerShortOpcional("Séries", (short) 1, (short) 50);
        Short repeticoes = io.lerShortOpcional("Repetições", (short) 1, (short) 200);
        Short descanso = io.lerShortOpcional("Tempo de descanso (segundos)", (short) 0, (short) 900);

        if (exercicioId == null && treino == null && ordem == null
                && series == null && repeticoes == null && descanso == null) {
            System.out.println();
            io.aviso("Nenhum dado informado para alteração.");
            io.pausar();
            return;
        }

        // TODO: atualizar o FichaExercicio via FichaService (campos null = manter)
        io.naoImplementado("Alterar vínculo #" + vinculoId, "FichaService");
    }

    private void vincularExercicio() {
        io.limparTela();
        io.exibirCabecalho("VINCULAR EXERCÍCIO À FICHA ATUAL");

        Long exercicioId = io.lerLong("ID do exercício");
        String treino = io.lerTextoObrigatorio("Identificador do treino (ex.: A, B, C)").toUpperCase();
        short ordem = io.lerShort("Ordem do exercício", (short) 1, (short) 99);
        short series = io.lerShort("Séries", (short) 1, (short) 50);
        short repeticoes = io.lerShort("Repetições", (short) 1, (short) 200);
        short descanso = io.lerShort("Tempo de descanso (segundos)", (short) 0, (short) 900);

        // TODO: vincular exercício à ficha ativa do aluno via FichaService
        io.naoImplementado(
                "Vincular exercício #" + exercicioId + " (treino " + treino + ", ordem " + ordem
                        + ", " + series + "x" + repeticoes + ", descanso " + descanso + "s)",
                "FichaService"
        );
    }

    private void desvincularExercicio() {
        io.limparTela();
        io.exibirCabecalho("DESVINCULAR EXERCÍCIO DA FICHA ATUAL");

        Long vinculoId = io.lerLong("ID do vínculo (ficha_exercicio)");
        if (!io.confirmar("Confirma remover o vínculo #" + vinculoId + " da ficha atual?")) {
            io.info("Operação cancelada.");
            io.pausar();
            return;
        }

        // TODO: remover FichaExercicio da ficha ativa via FichaService
        io.naoImplementado("Desvincular exercício (vínculo #" + vinculoId + ")", "FichaService");
    }
}
