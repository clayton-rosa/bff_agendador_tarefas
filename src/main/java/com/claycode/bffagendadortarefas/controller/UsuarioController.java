package com.claycode.bffagendadortarefas.controller;


import com.claycode.bffagendadortarefas.business.UsuarioService;
import com.claycode.bffagendadortarefas.business.dtos.in.*;
import com.claycode.bffagendadortarefas.business.dtos.out.EnderecoResponseDTO;
import com.claycode.bffagendadortarefas.business.dtos.out.TelefoneResponseDTO;
import com.claycode.bffagendadortarefas.business.dtos.out.UsuarioResponseDTO;
import com.claycode.bffagendadortarefas.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/usuario")
@Tag(name = "usuário", description = "Cadastro e login de usuário")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    @Operation(summary = "Salvar Usuário", description = "Cria um novo usuário")
    @ApiResponse(responseCode = "200", description = "Usuário salvo com sucesso")
    @ApiResponse(responseCode = "409", description = "Usuário já cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<UsuarioResponseDTO> salvarUsuario(@RequestBody UsuarioRequestDTO dto) {
        return ResponseEntity.ok(usuarioService.salvarUsuario(dto));
    }

    @PostMapping("/login")
    @Operation(summary = "Login Usuário", description = "Login do usuário")
    @ApiResponse(responseCode = "200", description = "Usuário logado com sucesso")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO dto) {
        return ResponseEntity.ok(usuarioService.login(dto));
    }

    @GetMapping
    @Operation(summary = "Buscar Dados de Usuário", description = "Busca dados de Usuários por email ")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado")
    @ApiResponse(responseCode = "403", description = "Usuário não cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<UsuarioResponseDTO> buscarUsuarioPorEmail(@RequestParam("email") String email,
                                                                    @RequestHeader(name = "Authorization",
                                                                            required = false) String token) {
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email, token));
    }

    @DeleteMapping("/{email}")
    @Operation(summary = "Deletar Usuário", description = "Deleta usuário po id")
    @ApiResponse(responseCode = "200", description = "Usuário deletado")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<Void> deletarUsuarioPorEmail(@PathVariable String email,
                                                       @RequestHeader(name = "Authorization",
                                                               required = false) String token) {
        usuarioService.deletarUsuarioPorEmail(email, token);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    @Operation(summary = "Atualizar Dados de Usuário", description = "Atualiza dados de usuário")
    @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<UsuarioResponseDTO> atualizarDadosUsuario(@RequestBody UsuarioAtualizaRequestDTO dto,
                                                                    @RequestHeader(name = "Authorization",
                                                                            required = false) String token) {
        return ResponseEntity.ok(usuarioService.atualizarDadosUsuario(dto, token));
    }

    @PutMapping("/endereco")
    @Operation(summary = "Atualizar Endereço de Usuário", description = "Atualiza endereço de usuário")
    @ApiResponse(responseCode = "200", description = "Endereço atualizado com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<EnderecoResponseDTO> atualizarDadosEndereco(@RequestBody EnderecoRequestDTO dto,
                                                                      @RequestParam("id") Long id,
                                                                      @RequestHeader(name = "Authorization",
                                                                              required = false) String token) {
        return ResponseEntity.ok(usuarioService.atualizarDadosEndereco(dto, id, token));
    }

    @PutMapping("/telefone")
    @Operation(summary = "Atualizar Telefone de Usuário", description = "Atualiza telefone de usuário")
    @ApiResponse(responseCode = "200", description = "Telefone atualizado com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<TelefoneResponseDTO> atualizarDadosTelefone(@RequestBody TelefoneRequestDTO dto,
                                                                      @RequestParam("id") Long id,
                                                                      @RequestHeader(name = "Authorization",
                                                                              required = false) String token) {
        return ResponseEntity.ok(usuarioService.atualizarDadosTelefone(dto, id, token));
    }

    @PostMapping("/endereco")
    @Operation(summary = "Salvar Endereço de Usuário", description = "Salva endereço de usuário")
    @ApiResponse(responseCode = "200", description = "Endereço salvo com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<EnderecoResponseDTO> salvarEndereco(@RequestBody EnderecoRequestDTO dto,
                                                              @RequestHeader(name = "Authorization",
                                                                      required = false) String token) {
        return ResponseEntity.ok(usuarioService.salvarEndereco(dto, token));
    }

    @PostMapping("/telefone")
    @Operation(summary = "Salvar Telefone de Usuário", description = "Salva telefone de usuário")
    @ApiResponse(responseCode = "200", description = "Telefone salvo com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<TelefoneResponseDTO> salvarTelefone(@RequestBody TelefoneRequestDTO dto,
                                                              @RequestHeader(name = "Authorization",
                                                                      required = false) String token) {
        return ResponseEntity.ok(usuarioService.salvarTelefone(dto, token));
    }
}
