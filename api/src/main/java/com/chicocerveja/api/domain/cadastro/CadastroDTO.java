package com.chicocerveja.api.domain.cadastro;

import org.antlr.v4.runtime.misc.NotNull;

public record CadastroDTO(@NotNull String nome, @NotNull String email, @NotNull String senha) {
}
