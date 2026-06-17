package com.zheiri.servicos.login.mapper;

import com.zheiri.servicos.cliente.dtos.ClienteDtoCadastro;
import com.zheiri.servicos.login.dtos.LoginDto;
import com.zheiri.servicos.login.entity.LoginEntity;

public class LoginMapper {

    // DTO-ENTITY
    public static LoginEntity DtoParaEntityLogin(ClienteDtoCadastro loginDto){
        LoginEntity loginEntity = new LoginEntity();

        loginEntity.setUserName(loginDto.getUserName());
        loginEntity.setSenha(loginDto.getSenha());
        return loginEntity;
    }

    // ENTITY-DTO
    public static LoginDto EntityParaDtoLogin(LoginEntity loginEntity){
        LoginDto loginDto = new LoginDto();

        loginDto.setUserName(loginEntity.getUserName());
        loginDto.setSenha(loginEntity.getSenha());
        return loginDto;
    }
}
