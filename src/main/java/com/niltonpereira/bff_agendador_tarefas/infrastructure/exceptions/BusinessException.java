package com.niltonpereira.bff_agendador_tarefas.infrastructure.exceptions;


public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
