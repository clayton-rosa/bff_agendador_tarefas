package com.claycode.bffagendadortarefas.infrastructure.client;

import com.claycode.bffagendadortarefas.business.dtos.in.*;
import com.claycode.bffagendadortarefas.business.dtos.out.EnderecoResponseDTO;
import com.claycode.bffagendadortarefas.business.dtos.out.TelefoneResponseDTO;
import com.claycode.bffagendadortarefas.business.dtos.out.UsuarioResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {


    @PostMapping
    UsuarioResponseDTO salvarUsuario(@RequestBody UsuarioRequestDTO dto);

    @PostMapping("/login")
    String login(@RequestBody LoginRequestDTO dto);

    @GetMapping
    UsuarioResponseDTO buscarUsuarioPorEmail(@RequestParam("email") String email,
                                             @RequestHeader("Authorization") String token);

    @DeleteMapping("/{email}")
    void deletarUsuarioPorEmail(@PathVariable String email,
                                @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioResponseDTO atualizarDadosUsuario(@RequestBody UsuarioAtualizaRequestDTO dto,
                                             @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoResponseDTO atualizarDadosEndereco(@RequestBody EnderecoRequestDTO dto,
                                               @RequestParam("id") Long id,
                                               @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    TelefoneResponseDTO atualizarDadosTelefone(@RequestBody TelefoneRequestDTO dto,
                                               @RequestParam("id") Long id,
                                               @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    EnderecoResponseDTO salvarEndereco(@RequestBody EnderecoRequestDTO dto,
                                       @RequestHeader("Authorization") String token);

    @PostMapping("/telefone")
    TelefoneResponseDTO salvarTelefone(@RequestBody TelefoneRequestDTO dto,
                                       @RequestHeader("Authorization") String token);
}
