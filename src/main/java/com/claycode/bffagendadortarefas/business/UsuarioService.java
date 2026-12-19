package com.claycode.bffagendadortarefas.business;


import com.claycode.bffagendadortarefas.business.dtos.in.*;
import com.claycode.bffagendadortarefas.business.dtos.out.EnderecoResponseDTO;
import com.claycode.bffagendadortarefas.business.dtos.out.TelefoneResponseDTO;
import com.claycode.bffagendadortarefas.business.dtos.out.UsuarioResponseDTO;
import com.claycode.bffagendadortarefas.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;

    public UsuarioResponseDTO salvarUsuario(UsuarioRequestDTO dto) {
        return usuarioClient.salvarUsuario(dto);
    }

    public String login(LoginRequestDTO dto) {
        return usuarioClient.login(dto);
    }

    public UsuarioResponseDTO buscarUsuarioPorEmail(String email, String token) {
        return usuarioClient.buscarUsuarioPorEmail(email, token);
    }

    public void deletarUsuarioPorEmail(String email, String token) {
        usuarioClient.deletarUsuarioPorEmail(email, token);
    }

    public UsuarioResponseDTO atualizarDadosUsuario(UsuarioAtualizaRequestDTO dto, String token) {
        return usuarioClient.atualizarDadosUsuario(dto, token);
    }

    public EnderecoResponseDTO atualizarDadosEndereco(EnderecoRequestDTO dto, Long id, String token) {
        return usuarioClient.atualizarDadosEndereco(dto, id, token);
    }

    public TelefoneResponseDTO atualizarDadosTelefone(TelefoneRequestDTO dto, Long id, String token) {
        return usuarioClient.atualizarDadosTelefone(dto, id, token);
    }

    public EnderecoResponseDTO salvarEndereco(EnderecoRequestDTO dto, String token) {
        return usuarioClient.salvarEndereco(dto, token);
    }

    public TelefoneResponseDTO salvarTelefone(TelefoneRequestDTO dto, String token) {
        return usuarioClient.salvarTelefone(dto, token);
    }
}
