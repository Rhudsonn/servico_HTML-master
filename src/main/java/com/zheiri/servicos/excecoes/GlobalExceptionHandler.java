package com.zheiri.servicos.excecoes;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    //Trata erro de recurso não encontrado.
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErroResponse> handleNotFound(ResourceNotFoundException ex){

        ErroResponse erro = new ErroResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    //Trata erro de regra de negócio
    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<ErroResponse> handleBusinessRule(BusinessRuleException ex){

        ErroResponse erro = new ErroResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(), ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    //Trata erro de duplicidade
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErroResponse> handleDuplicate(DuplicateResourceException ex){

        ErroResponse erro = new ErroResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(), ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    //Trata erro de validação
    //@Valid - @NotBlank - @NotNull - Pattern - @Email - @Size
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex){

        Map<String, String> erros = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> erros.put(error.getField(),error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(erros);
    }


    //Captura qualquer erro não tratado anteriormente.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> handleException(Exception ex){

        ErroResponse erro = new ErroResponse(LocalDateTime.now(), HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}
