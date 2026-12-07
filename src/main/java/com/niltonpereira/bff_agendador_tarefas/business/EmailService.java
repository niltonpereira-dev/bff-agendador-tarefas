
package com.niltonpereira.bff_agendador_tarefas.business;

import com.niltonpereira.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.niltonpereira.bff_agendador_tarefas.infrastructure.client.EmailClient;
import com.niltonpereira.notificacao.business.dto.TarefasDTO;
import com.niltonpereira.notificacao.infrastructure.exceptions.EmailException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class EmailService {

   private final EmailClient emailClient;



    public void enviaEmail(TarefasDTOResponse tarefasDTOResponse ){
        emailClient.enviarEmail(tarefasDTOResponse);
    }
}



