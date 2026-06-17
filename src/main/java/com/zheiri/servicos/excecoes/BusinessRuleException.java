package com.zheiri.servicos.excecoes;

public class BusinessRuleException extends RuntimeException {
    public BusinessRuleException(String mensagem){
        super(mensagem);
    }


}
