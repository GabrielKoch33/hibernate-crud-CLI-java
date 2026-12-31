package com.gabriel.orm.presentation;

import java.time.LocalDate;
import java.util.List;

/**
 * Submenu de fichas, exercícios vinculados e histórico de fichas do aluno.
 */
public class MenuFicha {

    private final ConsoleIO io;
    private final SessaoUsuario sessao;

    public MenuFicha(ConsoleIO io, SessaoUsuario sessao) {
        this.io = io;
        this.sessao = sessao;
    }

    public void exibir() {
        while (sessao.estaLogado()) {
            io.limparTela();
            io.exibirCabecalho("FICHAS", "Aluno: " + sessao.getDescricaoUsuario());

            io.exibirSecao("Minhas fichas");
            io.exibirOpcao(1, "Ver minhas fichas");
            io.exibirOpcao(2, "Ver ficha atual");
            io.exibirOpcao(3, "Cadastrar nova ficha");
            io.exibirOpcao(4, "Alterar ficha atual");
            io.exibirOpcao(5, "Excluir ficha");

            io.exibirSecao("Exercícios da ficha");
            io.exibirOpcao(6, "Vincular exercício à ficha atual");
            io.exibirOpcao(7, "Desvincular exercício da ficha atual");

            io.exibirSecao("Histórico");
            io.exibirOpcao(8, "Consultar histórico de fichas");
            io.exibirOpcao(9, "Ver fichas usadas em um período");

            System.out.println();
            io.exibirOpcaoSaida(0, "Voltar");

            int opcao = io.lerOpcao(0, 9);
            switch (opcao) {
                case 1 -> verMinhasFichas();
                case 2 -> verFichaAtual();
                case 3 -> cadastrarFicha();
                case 4 -> alterarFichaAtual();
                case 5 -> excluirFicha();
                case 6 -> vincularExercicio();
                case 7 -> desvincularExercicio();
                case 8 -> consultarHistorico();
                case 9 -> verFichasNoPeriodo();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void verMinhasFichas() {
        String[] cabecalhos = {"ID", "Divisão", "Frequência", "Status"};
        TabelaPaginada.exibirPaginado(io, "MINHAS FICHAS", cabecalhos, (pagina, tamanho) -> {
            // TODO: buscar fichas do aluno paginadas via FichaService (setFirstResult/setMaxResults)
            return new TabelaPaginada.Pagina(List.of(), 0);
        });
    }

    private void verFichaAtual() {
        io.limparTela();
        io.exibirCabecalho("FICHA ATUAL", "Exercícios organizados por treino e ordem");

        // TODO: carregar ficha ativa e exercícios via FichaService e exibir resumo (divisão, frequência, data início)
        String[] cabecalhos = {"ID Vínc.", "Treino", "Ordem", "Exercício", "Músculo", "Séries", "Reps", "Descanso (s)"};
        TabelaPaginada.exibir(io, cabecalhos, List.of());

        io.aviso("Consulta ainda não conectada ao FichaService.");
        io.pausar();
    }

    private void cadastrarFicha() {
        io.limparTela();
        io.exibirCabecalho("CADASTRAR NOVA FICHA");

        String divisao = io.lerTextoObrigatorio("Divisão (ex.: ABC, FULL_BODY)");
        short frequencia = io.lerShort("Frequência semanal", (short) 1, (short) 7);
        boolean ativarAgora = io.confirmar("Definir esta ficha como ficha atual agora?");

        // TODO: persistir ficha (e opcionalmente encerrar a anterior e abrir HistFichaAluno) via FichaService
        io.naoImplementado("Cadastrar ficha '" + divisao + "' (" + frequencia + "x/sem, ativar=" + ativarAgora + ")", "FichaService");
    }

    private void alterarFichaAtual() {
        io.limparTela();
        io.exibirCabecalho("ALTERAR FICHA ATUAL", "Encerra a ficha ativa e inicia a selecionada");

        Long fichaId = io.lerLong("ID da ficha que será ativada");
        LocalDate dataInicio = io.lerDataOpcional("Data de início", LocalDate.now());

        // TODO: trocar ficha ativa (preencher dataFim da anterior e criar novo HistFichaAluno) via FichaService
        io.naoImplementado("Ativar ficha #" + fichaId + " em " + dataInicio.format(ConsoleIO.FORMATO_DATA), "FichaService");
    }

    private void excluirFicha() {
        io.limparTela();
        io.exibirCabecalho("EXCLUIR FICHA");

        Long fichaId = io.lerLong("ID da ficha a excluir");
        if (!io.confirmar("Confirma a exclusão da ficha #" + fichaId + "?")) {
            io.info("Operação cancelada.");
            io.pausar();
            return;
        }

        // TODO: excluir ficha via FichaService (tratar erro caso haja histórico ou treinos vinculados)
        io.naoImplementado("Excluir ficha #" + fichaId, "FichaService");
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

    private void consultarHistorico() {
        String[] cabecalhos = {"ID Hist.", "ID Ficha", "Divisão", "Data Início", "Data Fim", "Status"};
        TabelaPaginada.exibirPaginado(io, "HISTÓRICO DE FICHAS", cabecalhos, (pagina, tamanho) -> {
            // TODO: buscar histórico de fichas paginado do aluno via FichaService
            return new TabelaPaginada.Pagina(List.of(), 0);
        });
    }

    private void verFichasNoPeriodo() {
        io.limparTela();
        io.exibirCabecalho("FICHAS USADAS NO PERÍODO");

        LocalDate dataInicio = io.lerData("Data inicial");
        LocalDate dataFim = io.lerData("Data final");
        if (dataFim.isBefore(dataInicio)) {
            System.out.println();
            io.erro("A data final não pode ser anterior à data inicial.");
            io.pausar();
            return;
        }

        String titulo = "FICHAS (" + dataInicio.format(ConsoleIO.FORMATO_DATA)
                + " a " + dataFim.format(ConsoleIO.FORMATO_DATA) + ")";
        String[] cabecalhos = {"ID Hist.", "ID Ficha", "Divisão", "Data Início", "Data Fim"};
        TabelaPaginada.exibirPaginado(io, titulo, cabecalhos, (pagina, tamanho) -> {
            // TODO: buscar fichas usadas no intervalo via FichaService
            return new TabelaPaginada.Pagina(List.of(), 0);
        });
    }
}
