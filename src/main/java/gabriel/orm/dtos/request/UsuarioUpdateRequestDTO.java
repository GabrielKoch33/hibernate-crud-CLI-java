package gabriel.orm.dtos.request;

import gabriel.orm.exceptions.usuario.NomeUsuarioInvalidoException;
import gabriel.orm.exceptions.usuario.SenhaFracaException;
import gabriel.orm.exceptions.usuario.UsernameInvalidoException;

public record UsuarioUpdateRequestDTO(Long id, String nome, String username, String senha) {

    public UsuarioUpdateRequestDTO {
        if (nome != null && nome.isBlank()) {
            throw new NomeUsuarioInvalidoException();
        }
        if (username != null && (username.isBlank() || username.length() > 30)) {
            throw new UsernameInvalidoException();
        }
        if (senha != null && (senha.isBlank() || senha.length() < 6)) {
            throw new SenhaFracaException();
        }
    }
}
