package com.gabriel.orm.presentation;

import java.time.LocalDate;
import java.util.List;

/**
 * Submenu de fichas, exercícios vinculados e histórico de fichas do aluno.
 */
public class MenuFicha {

    private final ConsoleIO io;
    private final SessaoUsuario sessao;
    private final MenuExerciciosFicha menuExerciciosFicha;

    public MenuFicha(ConsoleIO io, SessaoUsuario sessao) {
        this.io = io;
        this.sessao = sessao;
        this.menuExerciciosFicha = new MenuExerciciosFicha(io, sessao);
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
            io.exibirOpcao(6, "Editar exercícios da ficha atual");

            io.exibirSecao("Histórico");
            io.exibirOpcao(7, "Consultar histórico de fichas");
            io.exibirOpcao(8, "Ver fichas usadas em um período");

            System.out.println();
            io.exibirOpcaoSaida(0, "Voltar");

            int opcao = io.lerOpcao(0, 8);
            switch (opcao) {
                case 1 -> verMinhasFichas();
                case 2 -> verFichaAtual();
                case 3 -> cadastrarFicha();
                case 4 -> alterarFichaAtual();
                case 5 -> excluirFicha();
                case 6 -> menuExerciciosFicha.exibir();
                case 7 -> consultarHistorico();
                case 8 -> verFichasNoPeriodo();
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
        menuExerciciosFicha.listar();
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
