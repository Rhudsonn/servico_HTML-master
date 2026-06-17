package com.zheiri.servicos.excecoes;

import java.time.LocalDateTime;

public class ErroResponse {

    //Data e hora do erro.
    private LocalDateTime timestamp;

    //Código HTTP
    private Integer status;

    //Mensagem do erro.
    private String mensagem;

    public ErroResponse() {
    }

    public ErroResponse(LocalDateTime timestamp, Integer status, String mensagem) {
        this.timestamp = timestamp;
        this.status = status;
        this.mensagem = mensagem;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
