package com.zheiri.servicos.cliente.dtos;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class ClienteDtoCadastro {

    @NotBlank
    @Pattern(regexp = "^[A-Za-zÀ-ÿ ]+$")
    private String nome;


    @NotBlank
    @Email
    @Size(max=255)
    private String email;


    @NotBlank
    @Pattern(regexp = "^\\d{10,11}$")
    private String telefone;


    @NotNull
    @Past
    private LocalDate dataNascimento;

    @NotBlank
    @Size(min = 6, max = 30)
    @Pattern(regexp = "^[a-zA-Z0-9_]+$",message = "Username deve conter apenas letras, números e underline (_)")
    private String userName;

    @NotBlank
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
            message = "A senha deve ter no mínimo 8 caracteres, uma letra maiúscula, uma letra minúscula, um número e um caractere especial")
    private String senha;

    public ClienteDtoCadastro() {
    }

    public ClienteDtoCadastro(String nome, String email, String telefone, LocalDate dataNascimento, String userName, String senha) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
        this.userName = userName;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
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
}
