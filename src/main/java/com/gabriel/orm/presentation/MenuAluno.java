package com.gabriel.orm.presentation;

import com.gabriel.orm.models.Aluno;

import java.util.List;

/**
 * Submenu de gerenciamento da conta do aluno logado.
 */
public class MenuAluno {

    private final ConsoleIO io;
    private final SessaoUsuario sessao;

    public MenuAluno(ConsoleIO io, SessaoUsuario sessao) {
        this.io = io;
        this.sessao = sessao;
    }

    public void exibir() {
        while (sessao.estaLogado()) {
            io.limparTela();
            io.exibirCabecalho("MINHA CONTA", sessao.getDescricaoUsuario());

            io.exibirOpcao(1, "Ver meus dados");
            io.exibirOpcao(2, "Atualizar dados");
            io.exibirOpcao(3, "Alterar senha");
            io.exibirOpcaoSaida(0, "Voltar");

            int opcao = io.lerOpcao(0, 3);
            switch (opcao) {
                case 1 -> verMeusDados();
                case 2 -> atualizarDados();
                case 3 -> alterarSenha();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void verMeusDados() {
        io.limparTela();
        io.exibirCabecalho("MEUS DADOS");

        Aluno aluno = sessao.getAlunoLogado();
        String[] cabecalhos = {"ID", "Nome", "E-mail"};
        String[] linha = {
                aluno.getId() != null ? String.valueOf(aluno.getId()) : "-",
                aluno.getNome(),
                aluno.getEmail()
        };

        TabelaPaginada.exibir(io, cabecalhos, List.<String[]>of(linha));
        io.pausar();
    }

    private void atualizarDados() {
        io.limparTela();
        io.exibirCabecalho("ATUALIZAR DADOS", "Pressione Enter para manter o valor atual");

        Aluno atual = sessao.getAlunoLogado();
        io.info("Nome atual: " + atual.getNome());
        String novoNome = io.lerTextoOpcional("Novo nome");

        io.info("E-mail atual: " + atual.getEmail());
        String novoEmail = io.lerTextoOpcional("Novo e-mail");
        if (novoEmail != null && (!novoEmail.contains("@") || !novoEmail.contains("."))) {
            System.out.println();
            io.erro("E-mail inválido. Nenhuma alteração realizada.");
            io.pausar();
            return;
        }

        if (novoNome == null && novoEmail == null) {
            System.out.println();
            io.aviso("Nenhum dado informado para alteração.");
            io.pausar();
            return;
        }

        // TODO: atualizar via AlunoService e atualizar a referência na sessao
        io.naoImplementado("Atualizar dados do aluno", "AlunoService");
    }

    private void alterarSenha() {
        io.limparTela();
        io.exibirCabecalho("ALTERAR SENHA");

        String senhaAtual = io.lerTextoObrigatorio("Senha atual");
        String novaSenha = io.lerSenha("Nova senha");
        String confirmacao = io.lerTextoObrigatorio("Confirmar nova senha");

        if (!novaSenha.equals(confirmacao)) {
            System.out.println();
            io.erro("As senhas não conferem.");
            io.pausar();
            return;
        }

        // TODO: validar senhaAtual e salvar novaSenha via AlunoService
        io.naoImplementado("Alterar senha (verificação pendente)", "AlunoService");
    }
}
