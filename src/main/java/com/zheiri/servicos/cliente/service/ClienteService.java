package com.zheiri.servicos.cliente.service;

import com.zheiri.servicos.cliente.dtos.ClienteDtoCadastro;
import com.zheiri.servicos.cliente.entity.ClienteEntity;
import com.zheiri.servicos.cliente.mapper.ClienteMapper;
import com.zheiri.servicos.cliente.repository.ClienteRepository;
import com.zheiri.servicos.enums.Status;
import com.zheiri.servicos.excecoes.DuplicateResourceException;
import com.zheiri.servicos.excecoes.ErroResponse;
import com.zheiri.servicos.excecoes.ResourceNotFoundException;
import com.zheiri.servicos.login.entity.LoginEntity;
import com.zheiri.servicos.login.mapper.LoginMapper;
import com.zheiri.servicos.login.repository.LoginRepository;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final LoginRepository loginRepository;

    public ClienteService(ClienteRepository clienteRepository, LoginRepository loginRepository) {
        this.clienteRepository = clienteRepository;
        this.loginRepository = loginRepository;

    }

    //Criar
    public void CriarCliente(ClienteDtoCadastro clienteDtoCadastro) {

        if (clienteRepository.existsByEmail(clienteDtoCadastro.getEmail())) {
            throw new DuplicateResourceException("Email ja existente");
        }
        if (clienteRepository.existsByTelefone(clienteDtoCadastro.getTelefone())) {
            throw new DuplicateResourceException("Telefone ja existente");
        }
        if (loginRepository.existsByUserName(clienteDtoCadastro.getUserName())) {
            throw new DuplicateResourceException("Username ja existente");
        }
        ClienteEntity clienteEntity = ClienteMapper.DtoParaEntityCliente(clienteDtoCadastro);
        LoginEntity  loginEntity = LoginMapper.DtoParaEntityLogin(clienteDtoCadastro);

        //Iniciando sempre como status ativo.
        clienteEntity.setStatus(Status.ATIVO);

        loginRepository.save(loginEntity);

        //Associa o Login recém-salvo ao seu Cliente
        clienteEntity.setLogin(loginEntity);

        clienteRepository.save(clienteEntity);
    }

    //Listar

    //Atualizar

    //Excluir
}
