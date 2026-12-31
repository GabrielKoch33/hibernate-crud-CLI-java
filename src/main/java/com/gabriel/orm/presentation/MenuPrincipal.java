package com.gabriel.orm.presentation;

/**
 * Menu principal exibido após o aluno estar autenticado.
 */
public class MenuPrincipal {

    private final ConsoleIO io;
    private final SessaoUsuario sessao;
    private final MenuAluno menuAluno;
    private final MenuFicha menuFicha;
    private final MenuTreino menuTreino;
    private final MenuMusculoExercicio menuMusculoExercicio;

    public MenuPrincipal(ConsoleIO io, SessaoUsuario sessao) {
        this.io = io;
        this.sessao = sessao;
        this.menuAluno = new MenuAluno(io, sessao);
        this.menuFicha = new MenuFicha(io, sessao);
        this.menuTreino = new MenuTreino(io, sessao);
        this.menuMusculoExercicio = new MenuMusculoExercicio(io);
    }

    public void exibir() {
        while (sessao.estaLogado()) {
            io.limparTela();
            io.exibirCabecalho("MENU PRINCIPAL", "Aluno: " + sessao.getDescricaoUsuario());

            io.exibirOpcao(1, "Minha conta");
            io.exibirOpcao(2, "Fichas");
            io.exibirOpcao(3, "Treinos");
            io.exibirOpcao(4, "Músculos e Exercícios");
            io.exibirOpcaoSaida(0, "Sair da conta");

            int opcao = io.lerOpcao(0, 4);
            switch (opcao) {
                case 1 -> menuAluno.exibir();
                case 2 -> menuFicha.exibir();
                case 3 -> menuTreino.exibir();
                case 4 -> menuMusculoExercicio.exibir();
                case 0 -> {
                    if (io.confirmar("Deseja encerrar a sessão?")) {
                        sessao.encerrar();
                    }
                }
            }
        }
    }
}
