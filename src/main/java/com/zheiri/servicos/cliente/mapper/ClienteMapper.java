package com.zheiri.servicos.cliente.mapper;

import com.zheiri.servicos.cliente.dtos.ClienteDto;
import com.zheiri.servicos.cliente.dtos.ClienteDtoCadastro;
import com.zheiri.servicos.cliente.entity.ClienteEntity;

public class ClienteMapper {

    // DTO-ENTITY classe clienteDtoCadastro
    public static ClienteEntity DtoParaEntityCliente(ClienteDtoCadastro clienteDtoCadastro) {
        ClienteEntity clienteEntity = new ClienteEntity();

        clienteEntity.setNome(clienteDtoCadastro.getNome());
        clienteEntity.setTelefone(clienteDtoCadastro.getTelefone());
        clienteEntity.setEmail(clienteDtoCadastro.getEmail());
        clienteEntity.setDataNascimento(clienteDtoCadastro.getDataNascimento());
        return clienteEntity;
    }

    // ENTITY-DTO
    public static ClienteDto EntityParaDtoCliente(ClienteEntity clienteEntity) {
        ClienteDto clienteDto = new ClienteDto();

        clienteDto.setNome(clienteEntity.getNome());
        clienteDto.setTelefone(clienteEntity.getTelefone());
        clienteDto.setEmail(clienteEntity.getEmail());
        clienteDto.setDataNascimento(clienteEntity.getDataNascimento());
        return clienteDto;
    }



}
