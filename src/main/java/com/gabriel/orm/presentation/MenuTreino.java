package com.gabriel.orm.presentation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Submenu de treinos diários e séries/cargas executadas (TreinoSerie).
 */
public class MenuTreino {

    private final ConsoleIO io;
    private final SessaoUsuario sessao;

    public MenuTreino(ConsoleIO io, SessaoUsuario sessao) {
        this.io = io;
        this.sessao = sessao;
    }

    public void exibir() {
        while (sessao.estaLogado()) {
            io.limparTela();
            io.exibirCabecalho("TREINOS", "Aluno: " + sessao.getDescricaoUsuario());

            io.exibirSecao("Dias de treino");
            io.exibirOpcao(1, "Listar meus treinos");
            io.exibirOpcao(2, "Lançar treino (novo dia)");
            io.exibirOpcao(3, "Alterar ficha usada no treino");
            io.exibirOpcao(4, "Excluir dia de treino");

            io.exibirSecao("Exercícios executados e cargas");
            io.exibirOpcao(5, "Anotar dados de exercício no treino");
            io.exibirOpcao(6, "Alterar dados de exercício no treino");
            io.exibirOpcao(7, "Excluir dados de exercício feito");
            io.exibirOpcao(8, "Analisar evolução de carga por exercício");

            System.out.println();
            io.exibirOpcaoSaida(0, "Voltar");

            int opcao = io.lerOpcao(0, 8);
            switch (opcao) {
                case 1 -> listarMeusTreinos();
                case 2 -> lancarTreino();
                case 3 -> alterarFichaUsada();
                case 4 -> excluirDiaTreino();
                case 5 -> anotarDadosExercicio();
                case 6 -> alterarDadosExercicio();
                case 7 -> excluirDadosExercicio();
                case 8 -> analisarEvolucaoCarga();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void listarMeusTreinos() {
        String[] cabecalhos = {"ID Treino", "Data", "ID Ficha", "Divisão", "Dono da Ficha"};
        TabelaPaginada.exibirPaginado(io, "MEUS TREINOS", cabecalhos, (pagina, tamanho) -> {
            // TODO: listar treinos paginados do aluno via TreinoService
            return new TabelaPaginada.Pagina(List.of(), 0);
        });
    }

    private void lancarTreino() {
        io.limparTela();
        io.exibirCabecalho("LANÇAR TREINO", "Registra um novo dia de treino");

        LocalDate data = io.lerDataOpcional("Data do treino", LocalDate.now());
        Long fichaId = io.lerLongOpcional("ID da ficha usada (Enter = ficha atual)");

        // TODO: lançar dia de treino via TreinoService (se fichaId == null, usar ficha ativa do aluno)
        io.naoImplementado("Lançar treino em " + data.format(ConsoleIO.FORMATO_DATA)
                + (fichaId != null ? " (ficha #" + fichaId + ")" : " (ficha atual)"), "TreinoService");
    }

    private void alterarFichaUsada() {
        io.limparTela();
        io.exibirCabecalho("ALTERAR FICHA USADA NO TREINO", "É permitido informar a ficha de outro aluno");

        Long treinoId = io.lerLong("ID do treino");
        Long novaFichaId = io.lerLong("ID da nova ficha");

        // TODO: alterar ficha do treino via TreinoService (permitindo ficha de outro aluno)
        io.naoImplementado("Alterar ficha do treino #" + treinoId + " para ficha #" + novaFichaId, "TreinoService");
    }

    private void excluirDiaTreino() {
        io.limparTela();
        io.exibirCabecalho("EXCLUIR DIA DE TREINO");

        Long treinoId = io.lerLong("ID do treino a excluir");
        if (!io.confirmar("Confirma excluir o treino #" + treinoId + " e suas séries registradas?")) {
            io.info("Operação cancelada.");
            io.pausar();
            return;
        }

        // TODO: excluir treino (e séries) via TreinoService
        io.naoImplementado("Excluir treino #" + treinoId, "TreinoService");
    }

    private void anotarDadosExercicio() {
        io.limparTela();
        io.exibirCabecalho("ANOTAR DADOS DE EXERCÍCIO", "Registra uma série (TreinoSerie) no treino");

        Long treinoId = io.lerLong("ID do treino");
        Long exercicioId = io.lerLong("ID do exercício");
        short numeroSerie = io.lerShort("Número da série", (short) 1, (short) 50);
        short repeticoes = io.lerShort("Repetições realizadas", (short) 0, (short) 500);
        BigDecimal peso = io.lerBigDecimal("Carga (kg)");

        // TODO: persistir TreinoSerie via TreinoService
        io.naoImplementado(
                "Anotar treino #" + treinoId + ", exercício #" + exercicioId
                        + ", série " + numeroSerie + " (" + repeticoes + " reps, " + peso + " kg)",
                "TreinoService"
        );
    }

    private void alterarDadosExercicio() {
        io.limparTela();
        io.exibirCabecalho("ALTERAR DADOS DE EXERCÍCIO", "Identifique pela chave (treino, exercício, série)");

        Long treinoId = io.lerLong("ID do treino");
        Long exercicioId = io.lerLong("ID do exercício");
        short numeroSerie = io.lerShort("Número da série", (short) 1, (short) 50);
        short novasRepeticoes = io.lerShort("Novas repetições", (short) 0, (short) 500);
        BigDecimal novoPeso = io.lerBigDecimal("Nova carga (kg)");

        // TODO: atualizar TreinoSerie via TreinoService
        io.naoImplementado(
                "Alterar treino #" + treinoId + ", exercício #" + exercicioId
                        + ", série " + numeroSerie + " (" + novasRepeticoes + " reps, " + novoPeso + " kg)",
                "TreinoService"
        );
    }

    private void excluirDadosExercicio() {
        io.limparTela();
        io.exibirCabecalho("EXCLUIR DADOS DE EXERCÍCIO", "Remove uma série registrada (TreinoSerie)");

        Long treinoId = io.lerLong("ID do treino");
        Long exercicioId = io.lerLong("ID do exercício");
        short numeroSerie = io.lerShort("Número da série", (short) 1, (short) 50);

        if (!io.confirmar("Confirma remover a série " + numeroSerie
                + " do exercício #" + exercicioId + " no treino #" + treinoId + "?")) {
            io.info("Operação cancelada.");
            io.pausar();
            return;
        }

        // TODO: excluir TreinoSerie via TreinoService
        io.naoImplementado("Excluir série " + numeroSerie + " (treino #" + treinoId + ", exercício #" + exercicioId + ")", "TreinoService");
    }

    private void analisarEvolucaoCarga() {
        io.limparTela();
        io.exibirCabecalho("EVOLUÇÃO DE CARGA POR EXERCÍCIO");

        Long exercicioId = io.lerLong("ID do exercício");
        LocalDate dataInicio = io.lerData("Data inicial");
        LocalDate dataFim = io.lerDataOpcional("Data final", LocalDate.now());
        if (dataFim.isBefore(dataInicio)) {
            System.out.println();
            io.erro("A data final não pode ser anterior à data inicial.");
            io.pausar();
            return;
        }

        String titulo = "EVOLUÇÃO — EXERCÍCIO #" + exercicioId
                + " (" + dataInicio.format(ConsoleIO.FORMATO_DATA) + " a " + dataFim.format(ConsoleIO.FORMATO_DATA) + ")";
        String[] cabecalhos = {"Data", "Série", "Reps", "Carga (kg)", "Variação"};
        TabelaPaginada.exibirPaginado(io, titulo, cabecalhos, (pagina, tamanho) -> {
            // TODO: consultar evolução de carga paginada via TreinoService
            return new TabelaPaginada.Pagina(List.of(), 0);
        });
    }
}
