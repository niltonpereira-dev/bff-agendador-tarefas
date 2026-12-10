package com.niltonpereira.bff_agendador_tarefas.business.dto.in;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginRequest {

    private String nome;
    private String email;
    private String senha;
}
