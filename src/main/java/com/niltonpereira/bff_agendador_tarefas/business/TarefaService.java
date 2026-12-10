package com.niltonpereira.bff_agendador_tarefas.business;

import com.niltonpereira.bff_agendador_tarefas.business.dto.in.TarefasDTORequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.niltonpereira.bff_agendador_tarefas.business.enums.StatusNotificacaoEnum;
import com.niltonpereira.bff_agendador_tarefas.infrastructure.client.TarefasClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefasClient tarefasClient;

    public TarefasDTOResponse gravarTarefa(String token, TarefasDTORequest tarefasDTORequest){
        return tarefasClient.gravarTarefas(tarefasDTORequest,token);
    }

    public List<TarefasDTOResponse> buscarTarefasAgendadasPorPeriodo(LocalDateTime dataInicial,
                                                                     LocalDateTime dataFinal,
                                                                     String token){
        return tarefasClient.buscarListaDeTarefasPorPeriodo(dataInicial, dataFinal, token);
    }

    public List<TarefasDTOResponse> buscarTarefasPorEmail(String token){
        return tarefasClient.buscarTarefasPorEmail(token);
    }

    public void deletaTarefaPorId(String id, String token){
        tarefasClient.deletaPorId(id, token);
    }

    public TarefasDTOResponse alterarStatus(StatusNotificacaoEnum status, String id, String token){
        return  tarefasClient.alterarStatusNotificação(status, id, token);
    }

    public TarefasDTOResponse updateTarefas(TarefasDTORequest tarefasDTORequest, String id, String token){
       return tarefasClient.updateTarefas(tarefasDTORequest, id, token);
    }

}
