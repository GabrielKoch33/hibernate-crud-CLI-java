package com.gabriel.orm.presentation;

import java.util.List;

/**
 * Submenu de cadastro e consulta de músculos e exercícios.
 */
public class MenuMusculoExercicio {

    private final ConsoleIO io;

    public MenuMusculoExercicio(ConsoleIO io) {
        this.io = io;
    }

    public void exibir() {
        while (true) {
            io.limparTela();
            io.exibirCabecalho("MÚSCULOS E EXERCÍCIOS");

            io.exibirSecao("Exercícios");
            io.exibirOpcao(1, "Listar exercícios");
            io.exibirOpcao(2, "Cadastrar exercício");
            io.exibirOpcao(3, "Alterar exercício");
            io.exibirOpcao(4, "Apagar exercício");

            io.exibirSecao("Músculos");
            io.exibirOpcao(5, "Listar músculos");
            io.exibirOpcao(6, "Cadastrar músculo");
            io.exibirOpcao(7, "Alterar músculo");
            io.exibirOpcao(8, "Apagar músculo");

            System.out.println();
            io.exibirOpcaoSaida(0, "Voltar");

            int opcao = io.lerOpcao(0, 8);
            switch (opcao) {
                case 1 -> listarExercicios();
                case 2 -> cadastrarExercicio();
                case 3 -> alterarExercicio();
                case 4 -> apagarExercicio();
                case 5 -> listarMusculos();
                case 6 -> cadastrarMusculo();
                case 7 -> alterarMusculo();
                case 8 -> apagarMusculo();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void listarExercicios() {
        io.limparTela();
        io.exibirCabecalho("LISTAR EXERCÍCIOS", "Filtro opcional por músculo");

        Long musculoId = io.lerLongOpcional("ID do músculo para filtrar");
        String titulo = musculoId != null
                ? "EXERCÍCIOS (Músculo #" + musculoId + ")"
                : "EXERCÍCIOS";

        String[] cabecalhos = {"ID", "Nome", "ID Músculo", "Músculo Alvo", "Região"};
        TabelaPaginada.exibirPaginado(io, titulo, cabecalhos, (pagina, tamanho) -> {
            // TODO: listar exercícios paginados (com filtro opcional por musculoId) via ExercicioService
            return new TabelaPaginada.Pagina(List.of(), 0);
        });
    }

    private void cadastrarExercicio() {
        io.limparTela();
        io.exibirCabecalho("CADASTRAR EXERCÍCIO");

        String nome = io.lerTextoObrigatorio("Nome do exercício");
        Long musculoId = io.lerLong("ID do músculo principal");

        // TODO: cadastrar exercício via ExercicioService
        io.naoImplementado("Cadastrar exercício '" + nome + "' (músculo #" + musculoId + ")", "ExercicioService");
    }

    private void alterarExercicio() {
        io.limparTela();
        io.exibirCabecalho("ALTERAR EXERCÍCIO", "Pressione Enter para manter o valor atual");

        Long id = io.lerLong("ID do exercício");
        String novoNome = io.lerTextoOpcional("Novo nome");
        Long novoMusculoId = io.lerLongOpcional("Novo ID do músculo principal");

        if (novoNome == null && novoMusculoId == null) {
            System.out.println();
            io.aviso("Nenhum dado informado para alteração.");
            io.pausar();
            return;
        }

        // TODO: alterar exercício via ExercicioService
        io.naoImplementado("Alterar exercício #" + id, "ExercicioService");
    }

    private void apagarExercicio() {
        io.limparTela();
        io.exibirCabecalho("APAGAR EXERCÍCIO");

        Long id = io.lerLong("ID do exercício");
        if (!io.confirmar("Confirma a exclusão do exercício #" + id + "?")) {
            io.info("Operação cancelada.");
            io.pausar();
            return;
        }

        // TODO: apagar exercício via ExercicioService (tratar erro se estiver em fichas/treinos)
        io.naoImplementado("Apagar exercício #" + id, "ExercicioService");
    }

    private void listarMusculos() {
        String[] cabecalhos = {"ID", "Músculo Alvo", "Região"};
        TabelaPaginada.exibirPaginado(io, "MÚSCULOS", cabecalhos, (pagina, tamanho) -> {
            // TODO: listar músculos paginados via MusculoService
            return new TabelaPaginada.Pagina(List.of(), 0);
        });
    }

    private void cadastrarMusculo() {
        io.limparTela();
        io.exibirCabecalho("CADASTRAR MÚSCULO");

        String musculoAlvo = io.lerTextoObrigatorio("Nome do músculo principal");
        String regiao = io.lerTextoObrigatorio("Região");

        // TODO: cadastrar músculo via MusculoService
        io.naoImplementado("Cadastrar músculo '" + musculoAlvo + "' (" + regiao + ")", "MusculoService");
    }

    private void alterarMusculo() {
        io.limparTela();
        io.exibirCabecalho("ALTERAR MÚSCULO", "Pressione Enter para manter o valor atual");

        Long id = io.lerLong("ID do músculo");
        String novoNome = io.lerTextoOpcional("Novo nome do músculo principal");
        String novaRegiao = io.lerTextoOpcional("Nova região");

        if (novoNome == null && novaRegiao == null) {
            System.out.println();
            io.aviso("Nenhum dado informado para alteração.");
            io.pausar();
            return;
        }

        // TODO: alterar músculo via MusculoService
        io.naoImplementado("Alterar músculo #" + id, "MusculoService");
    }

    private void apagarMusculo() {
        io.limparTela();
        io.exibirCabecalho("APAGAR MÚSCULO");

        Long id = io.lerLong("ID do músculo");
        if (!io.confirmar("Confirma a exclusão do músculo #" + id + "?")) {
            io.info("Operação cancelada.");
            io.pausar();
            return;
        }

        // TODO: apagar músculo via MusculoService (tratar erro se houver exercícios vinculados)
        io.naoImplementado("Apagar músculo #" + id, "MusculoService");
    }
}
