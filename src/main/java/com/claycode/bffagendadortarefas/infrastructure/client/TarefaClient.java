package com.claycode.bffagendadortarefas.infrastructure.client;

import com.claycode.bffagendadortarefas.business.dtos.in.TarefaRequestDTO;
import com.claycode.bffagendadortarefas.business.dtos.out.TarefaResponseDTO;
import com.claycode.bffagendadortarefas.infrastructure.enums.StatusNotificacaoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "tarefa", url = "${agendador_tarefas.url}")
public interface TarefaClient {

    @PostMapping
    TarefaResponseDTO gravarTarefa(@RequestBody TarefaRequestDTO dto,
                                   @RequestHeader("Authorization") String token);

    @GetMapping("/eventos")
    List<TarefaResponseDTO> buscarTarefasAgendadasPorPeriodo(
            @RequestParam("dataInicial") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam("dataFinal") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader("Authorization") String token);

    @GetMapping
    List<TarefaResponseDTO> buscarTarefasPorEmail(@RequestHeader("Authorization") String token);

    @DeleteMapping
    void deletarTarefaPorId(@RequestParam("id") String id,
                            @RequestHeader("Authorization") String token);

    @PatchMapping
    TarefaResponseDTO alterarStatusNotificacao(@RequestParam("status") StatusNotificacaoEnum status,
                                               @RequestParam("id") String id,
                                               @RequestHeader("Authorization") String token);

    @PutMapping
    TarefaResponseDTO atualizarDadosTarefa(@RequestBody TarefaRequestDTO dto,
                                           @RequestParam("id") String id,
                                           @RequestHeader("Authorization") String token);
}
