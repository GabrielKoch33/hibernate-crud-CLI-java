package gabriel.orm.dtos.request;

import gabriel.orm.exceptions.usuario.SenhaFracaException;
import gabriel.orm.exceptions.usuario.UsernameInvalidoException;

public record UsuarioLoginRequestDTO(String username, String senha) {

    public UsuarioLoginRequestDTO {
        if (username == null || username.isBlank() || username.length() > 30) throw new UsernameInvalidoException();

        if (senha == null || senha.isBlank() || senha.length() < 6) throw new SenhaFracaException();
    }
}
