package com.claycode.bffagendadortarefas.business.dtos.in;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioAtualizaRequestDTO {

    private String nome;
    private String email;
    private String senha;
}
