package com.niltonpereira.bff_agendador_tarefas.infrastructure.client;




import com.niltonpereira.bff_agendador_tarefas.business.dto.in.TarefasDTORequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.niltonpereira.bff_agendador_tarefas.business.enums.StatusNotificacaoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
public interface EmailClient {

    void enviarEmail(@RequestBody TarefasDTOResponse tarefasDTOResponse );


}
