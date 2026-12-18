package com.claycode.bffagendadortarefas.business;


import com.claycode.bffagendadortarefas.business.dtos.EnderecoDTO;
import com.claycode.bffagendadortarefas.business.dtos.LoginDTO;
import com.claycode.bffagendadortarefas.business.dtos.TelefoneDTO;
import com.claycode.bffagendadortarefas.business.dtos.UsuarioDTO;
import com.claycode.bffagendadortarefas.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;

    public UsuarioDTO salvarUsuario(UsuarioDTO dto) {
        return usuarioClient.salvarUsuario(dto);
    }

    public String login(LoginDTO dto) {
        return usuarioClient.login(dto);
    }

    public UsuarioDTO buscarUsuarioPorEmail(String email, String token) {
        return usuarioClient.buscarUsuarioPorEmail(email, token);
    }

    public void deletarUsuarioPorEmail(String email, String token) {
        usuarioClient.deletarUsuarioPorEmail(email, token);
    }

    public UsuarioDTO atualizarDadosUsuario(UsuarioDTO dto, String token) {
        return usuarioClient.atualizarDadosUsuario(dto, token);
    }

    public EnderecoDTO atualizarDadosEndereco(EnderecoDTO dto, Long id, String token) {
        return usuarioClient.atualizarDadosEndereco(dto, id, token);
    }

    public TelefoneDTO atualizarDadosTelefone(TelefoneDTO dto, Long id, String token) {
        return usuarioClient.atualizarDadosTelefone(dto, id, token);
    }

    public EnderecoDTO salvarEndereco(EnderecoDTO dto, String token) {
        return usuarioClient.salvarEndereco(dto, token);
    }

    public TelefoneDTO salvarTelefone(TelefoneDTO dto, String token) {
        return usuarioClient.salvarTelefone(dto, token);
    }
}
