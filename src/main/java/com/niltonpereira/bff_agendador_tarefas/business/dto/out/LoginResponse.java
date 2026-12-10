package com.niltonpereira.bff_agendador_tarefas.business.dto.out;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponse {

    private String nome;
    private String email;
}
