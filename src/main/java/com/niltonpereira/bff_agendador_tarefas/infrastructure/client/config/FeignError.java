package com.niltonpereira.bff_agendador_tarefas.infrastructure.client.config;

import com.niltonpereira.bff_agendador_tarefas.infrastructure.exceptions.BusinessException;
import com.niltonpereira.bff_agendador_tarefas.infrastructure.exceptions.ConflictException;
import com.niltonpereira.bff_agendador_tarefas.infrastructure.exceptions.IllegalArgumentException;
import com.niltonpereira.bff_agendador_tarefas.infrastructure.exceptions.ResourceNotFoundException;
import com.niltonpereira.bff_agendador_tarefas.infrastructure.exceptions.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class FeignError implements ErrorDecoder {



    @Override
    public Exception decode(String methodKey, Response response) {

        String menssagemErro = menssagemErro(response);

        switch (response.status()){
            case 409:
                return new ConflictException("Erro: " + menssagemErro);
            case 403:
                return new ResourceNotFoundException("Erro: " + menssagemErro);
            case 401:
                return new UnauthorizedException("Erro: " + menssagemErro);
            case 400:
                return new IllegalArgumentException("Erro: " + menssagemErro);
            default:
                return new BusinessException("Erro: " + menssagemErro);
        }

    }

    private String menssagemErro(Response response) {
        try {
            if (Objects.isNull(response.body())) {
                return "";
            }
            String mensagemErro = new String(response.body().asInputStream().readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return "";
    }
}
