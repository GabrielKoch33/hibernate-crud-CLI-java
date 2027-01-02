package com.gabriel.orm.presentation;

import com.gabriel.orm.models.Aluno;
import com.gabriel.orm.service.AlunoService;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.Scanner;

/**
 * Ponto de entrada da camada de apresentação CLI (autenticação e cadastro inicial).
 */
public class MenuAcesso {

    private final ConsoleIO io;
    private final SessaoUsuario sessao;
    private final MenuPrincipal menuPrincipal;
    private final AlunoService alunoService;

    public MenuAcesso() {
        this(
             new ConsoleIO(new Scanner(System.in)),
             new SessaoUsuario()
        );
    }

    public MenuAcesso(ConsoleIO io, SessaoUsuario sessao) {
        this.io = io;
        this.sessao = sessao;
        this.menuPrincipal = new MenuPrincipal(io, sessao);
        this.alunoService = new AlunoService();

    }

    public void exibir() {
        while (true) {
            io.limparTela();
            io.exibirCabecalho("ACADEMIA CLI", "Gerenciamento de Fichas, Exercícios e Treinos");

            io.exibirOpcao(1, "Entrar");
            io.exibirOpcao(2, "Cadastrar aluno");
            io.exibirOpcaoSaida(0, "Sair");

            int opcao = io.lerOpcao(0, 2);
            switch (opcao) {
                case 1 -> entrar();
                case 2 -> cadastrar();
                case 0 -> {
                    io.limparTela();
                    io.info("Até logo!");
                    return;
                }
            }
        }
    }

    private void entrar() {
        io.limparTela();
        io.exibirCabecalho("ENTRAR", "Informe suas credenciais de acesso");

        String email = io.lerEmail("E-mail");
        String senha = io.lerTextoObrigatorio("Senha");

        // TODO: autenticar via AlunoService (email, senha) e chamar sessao.iniciar(alunoAutenticado)
        Optional<Aluno> aluno = Optional.ofNullable(alunoService.realizarLogin(email, senha));


        if (sessao.estaLogado()) {
            menuPrincipal.exibir();
        }
    }

    private void cadastrar() {
        io.limparTela();
        io.exibirCabecalho("CADASTRAR ALUNO", "Crie uma nova conta");

        String nome = io.lerTextoObrigatorio("Nome");
        String email = io.lerEmail("E-mail");
        String senha = io.lerSenha("Senha");
        String confirmacao = io.lerTextoObrigatorio("Confirmar senha");

        if (!senha.equals(confirmacao)) {
            System.out.println();
            io.erro("As senhas não conferem.");
            io.pausar();
            return;
        }

        // TODO: cadastrar via AlunoService (nome, email, senha) e opcionalmente iniciar sessão
        io.naoImplementado("Cadastrar aluno (" + nome + " / " + email + ")", "AlunoService");
    }
}
