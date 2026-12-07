package com.niltonpereira.bff_agendador_tarefas.business;

import com.niltonpereira.bff_agendador_tarefas.business.dto.in.LoginRequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.niltonpereira.bff_agendador_tarefas.business.enums.StatusNotificacaoEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CronService {

    private final TarefaService tarefaService;
    private final EmailService emailService;
    private final UsuarioService usuarioService;

    @Value("${usuario.email}")
    private String email;

    @Value("${usuario.senha}")
    private String senha;

    @Scheduled(cron = "${cron.horario}")
    public void buscaTarefaProximaHora() {
        String token = login(converterParaRequestDTO());

        LocalDateTime horaFutura = LocalDateTime.now().plusHours(1);

        LocalDateTime horaFuturaMaisCinco = LocalDateTime.now().plusMinutes(5);

        List<TarefasDTOResponse> listaTarefas = tarefaService.buscarTarefasAgendadasPorPeriodo(
                horaFutura,
                horaFuturaMaisCinco,
                token
        );

        listaTarefas.forEach(tarefa -> {
            emailService.enviaEmail(tarefa);
            tarefaService.alterarStatus(StatusNotificacaoEnum.NOTIFICADO, tarefa.getId(), token);

        });
    }

    public String login(LoginRequest loginRequest) {
        return usuarioService.loginUsuario(loginRequest);
    }

    public LoginRequest converterParaRequestDTO() {
        return LoginRequest.builder()
                .email(email)
                .senha(senha)
                .build();
    }

}
