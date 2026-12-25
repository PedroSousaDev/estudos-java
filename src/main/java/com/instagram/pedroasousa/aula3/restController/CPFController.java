package com.instagram.pedroasousa.aula3.restController;

import  com.instagram.pedroasousa.aula3.bussiness.CPFBussiness;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CPFController {

    @Autowired
    CPFBussiness  cpfBussiness;

    @GetMapping
    public String validaCPF(
            @RequestBody
            String cpf
    ){
        return cpfBussiness.validaCPF(cpf) ? "CPF Válido" : "CPF Inválido";
    }
}