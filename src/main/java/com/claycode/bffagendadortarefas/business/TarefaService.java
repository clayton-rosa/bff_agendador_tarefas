package com.claycode.bffagendadortarefas.business;


import com.claycode.bffagendadortarefas.business.dtos.in.TarefaRequestDTO;
import com.claycode.bffagendadortarefas.business.dtos.out.TarefaResponseDTO;
import com.claycode.bffagendadortarefas.infrastructure.client.TarefaClient;
import com.claycode.bffagendadortarefas.infrastructure.enums.StatusNotificacaoEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaClient tarefaClient;

    public TarefaResponseDTO gravarTarefa(TarefaRequestDTO dto, String token) {
        return tarefaClient.gravarTarefa(dto, token);
    }

    public List<TarefaResponseDTO> buscarTarefasAgendadasPorPeriodo(LocalDateTime dataInicial,
                                                                    LocalDateTime dataFinal,
                                                                    String token) {
        return tarefaClient.buscarTarefasAgendadasPorPeriodo(dataInicial, dataFinal, token);
    }

    public List<TarefaResponseDTO> buscarTarefasPorEmail(String token) {
        return tarefaClient.buscarTarefasPorEmail(token);
    }

    public void deletarTarefaPorId(String id, String token) {
        tarefaClient.deletarTarefaPorId(id, token);
    }

    public TarefaResponseDTO alterarStatusNotificacao(StatusNotificacaoEnum status, String id, String token) {
        return tarefaClient.alterarStatusNotificacao(status, id, token);
    }

    public TarefaResponseDTO atualizarDadosTarefa(TarefaRequestDTO dto, String id, String token) {
        return tarefaClient.atualizarDadosTarefa(dto, id, token);
    }
}
