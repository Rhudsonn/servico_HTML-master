package com.zheiri.servicos.login.service;

import com.zheiri.servicos.excecoes.ResourceNotFoundException;
import com.zheiri.servicos.login.dtos.LoginDto;
import com.zheiri.servicos.login.entity.LoginEntity;
import com.zheiri.servicos.login.mapper.LoginMapper;
import com.zheiri.servicos.login.repository.LoginRepository;
import org.springframework.stereotype.Service;


@Service
public class LoginService {

   private LoginRepository loginRepository;

    public LoginService(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    public LoginDto realizarLogin(LoginDto loginDto){

        LoginEntity  loginEntity = loginRepository.findByUserNameAndSenha(loginDto.getUserName(),loginDto.getSenha())
                .orElseThrow(() ->new ResourceNotFoundException("Usuário ou senha incoreta."));

        return LoginMapper.EntityParaDtoLogin(loginEntity);
    }
}
