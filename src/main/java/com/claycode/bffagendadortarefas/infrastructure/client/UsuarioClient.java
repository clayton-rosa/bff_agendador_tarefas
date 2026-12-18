package com.claycode.bffagendadortarefas.infrastructure.client;

import com.claycode.bffagendadortarefas.business.dtos.EnderecoDTO;
import com.claycode.bffagendadortarefas.business.dtos.LoginDTO;
import com.claycode.bffagendadortarefas.business.dtos.TelefoneDTO;
import com.claycode.bffagendadortarefas.business.dtos.UsuarioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {


    @PostMapping
    UsuarioDTO salvarUsuario(@RequestBody UsuarioDTO dto);

    @PostMapping("/login")
    String login(@RequestBody LoginDTO dto);

    @GetMapping
    UsuarioDTO buscarUsuarioPorEmail(@RequestParam("email") String email,
                                     @RequestHeader("Authorization") String token);

    @DeleteMapping("/{email}")
    void deletarUsuarioPorEmail(@PathVariable String email,
                                @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioDTO atualizarDadosUsuario(@RequestBody UsuarioDTO dto,
                                     @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoDTO atualizarDadosEndereco(@RequestBody EnderecoDTO dto,
                                       @RequestParam("id") Long id,
                                       @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    TelefoneDTO atualizarDadosTelefone(@RequestBody TelefoneDTO dto,
                                       @RequestParam("id") Long id,
                                       @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    EnderecoDTO salvarEndereco(@RequestBody EnderecoDTO dto,
                               @RequestHeader("Authorization") String token);

    @PostMapping("/telefone")
    TelefoneDTO salvarTelefone(@RequestBody TelefoneDTO dto,
                               @RequestHeader("Authorization") String token);
}
