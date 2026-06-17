package com.zheiri.servicos.cliente.dtos;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class ClienteDto {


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

    public ClienteDto() {
    }

    public ClienteDto(String nome, String email, String telefone, LocalDate dataNascimento) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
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
}
