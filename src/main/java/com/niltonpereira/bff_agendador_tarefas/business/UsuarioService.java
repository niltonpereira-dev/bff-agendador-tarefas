package com.niltonpereira.bff_agendador_tarefas.business;

import com.niltonpereira.bff_agendador_tarefas.business.dto.in.EnderecoDTORequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.in.LoginRequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.in.TelefoneDTORequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.in.UsuarioDTORequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.out.ViaCepDTOResponse;
import com.niltonpereira.bff_agendador_tarefas.infrastructure.client.UsuarioClient;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;




    public UsuarioDTORequest salvarUsuario(UsuarioDTORequest usuarioDTO){

       return usuarioClient.salvarUsuario(usuarioDTO);
    }

    public String loginUsuario(LoginRequest loginRequest){
        return usuarioClient.login(loginRequest);
     }

     public UsuarioDTORequest buscarUsuarioPorEmail(String email, String token){
       return usuarioClient.buscarUsuarioPorEmail(email, token);
     }

     public void deletaUsuarioPorEmail(String email, String token){
        usuarioClient.deletePorEmail(email, token);
     }

     public UsuarioDTORequest atualizarDadosUsuario(String token, UsuarioDTORequest usuarioDTO){
        return usuarioClient.atualizarDadosUsuario(usuarioDTO, token);
     }

     public EnderecoDTORequest atualizarEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO, String token){
        return usuarioClient.atualizarEndereco(enderecoDTO, idEndereco, token);
     }

     public TelefoneDTORequest atualizaTelefone(Long id, TelefoneDTORequest telefoneDTO, String token){
        return usuarioClient.atualizarTelefone(telefoneDTO, id, token);
     }

     public EnderecoDTORequest cadastraEndereco(String token, EnderecoDTORequest enderecoDTO){
        return usuarioClient.cadastroEndereco(enderecoDTO, token);
     }

     public TelefoneDTORequest cadastraTelefone(String token, TelefoneDTORequest telefoneDTO){
        return usuarioClient.cadastroTelefone(telefoneDTO, token);
     }

     public ViaCepDTOResponse buscarEnderecoPorCep(String cep) {
         return usuarioClient.buscarDadosCep(cep);
     }

}
