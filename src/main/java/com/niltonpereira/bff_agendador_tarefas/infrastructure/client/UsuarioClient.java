package com.niltonpereira.bff_agendador_tarefas.infrastructure.client;



import com.niltonpereira.bff_agendador_tarefas.business.dto.in.EnderecoDTORequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.in.LoginRequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.in.TelefoneDTORequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.in.UsuarioDTORequest;
import com.niltonpereira.bff_agendador_tarefas.business.dto.out.ViaCepDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @GetMapping
    UsuarioDTORequest buscarUsuarioPorEmail(@RequestParam("email") String email,
                                            @RequestHeader("Authorization") String token);


    @PostMapping
    UsuarioDTORequest salvarUsuario(@RequestBody UsuarioDTORequest usuarioDTO);


    @PostMapping("/login")
    String login(@RequestBody LoginRequest loginRequest);


    @DeleteMapping("/{email}")
    void deletePorEmail(@PathVariable String email,
                        @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioDTORequest atualizarDadosUsuario(@RequestBody UsuarioDTORequest usuarioDTO,
                                            @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoDTORequest atualizarEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                         @RequestParam ("id") Long id,
                                         @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    TelefoneDTORequest atualizarTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                         @RequestParam("id") Long id,
                                         @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    EnderecoDTORequest cadastroEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                        @RequestHeader("Authorization") String token);

    @PostMapping("/telefone")
    TelefoneDTORequest cadastroTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                        @RequestHeader("Authorization") String token);



    @GetMapping("/endereco/{cep}")
    ViaCepDTOResponse buscarDadosCep(@PathVariable String cep);
}
