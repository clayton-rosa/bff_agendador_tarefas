package com.claycode.bffagendadortarefas.infrastructure.client;

import com.claycode.bffagendadortarefas.business.dtos.out.TarefaResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
public interface EmailClient {

    @PostMapping
    void enviarEmail(@RequestBody TarefaResponseDTO dto);
}
