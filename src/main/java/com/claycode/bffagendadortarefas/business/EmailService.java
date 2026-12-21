package com.claycode.bffagendadortarefas.business;

import com.claycode.bffagendadortarefas.business.dtos.out.TarefaResponseDTO;
import com.claycode.bffagendadortarefas.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailClient emailClient;

    public void enviarEmail(TarefaResponseDTO dto) {
        emailClient.enviarEmail(dto);
    }
}
