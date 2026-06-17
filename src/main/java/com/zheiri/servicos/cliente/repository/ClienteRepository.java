package com.zheiri.servicos.cliente.repository;

import com.zheiri.servicos.cliente.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {

    boolean existsByEmail(String email);
    boolean existsByTelefone(String telefone);

    Optional<ClienteEntity> findByEmailAndTelefone(String email, String telefone);
}
