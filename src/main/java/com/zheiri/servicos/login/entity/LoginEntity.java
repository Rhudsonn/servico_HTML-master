package com.zheiri.servicos.login.entity;

import com.zheiri.servicos.cliente.entity.ClienteEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "login")
public class LoginEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String userName;

    @Column( nullable = false)
    private String senha;

    @OneToOne(mappedBy = "login")
    private ClienteEntity cliente;

    public LoginEntity() {
    }

    public LoginEntity(Long id, String userName, String senha, ClienteEntity cliente) {
        this.id = id;
        this.userName = userName;
        this.senha = senha;
        this.cliente = cliente;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public ClienteEntity getCliente() {
        return cliente;
    }

    public void setCliente(ClienteEntity cliente) {
        this.cliente = cliente;
    }
}
