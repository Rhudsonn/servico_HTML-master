package com.zheiri.servicos.login.repository;

import com.zheiri.servicos.login.entity.LoginEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoginRepository extends JpaRepository<LoginEntity, Long> {

    boolean existsByUserName(String userName);

    Optional<LoginEntity> findByUserNameAndSenha(String userName, String senha);
}
