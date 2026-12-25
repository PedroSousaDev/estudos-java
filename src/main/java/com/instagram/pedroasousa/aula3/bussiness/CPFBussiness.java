package com.instagram.pedroasousa.aula3.bussiness;

import org.springframework.stereotype.Service;

@Service
public class CPFBussiness {
    
    public Boolean validaCPF(String cpf){
        //Limpar a String
        cpf = cpf
                .replace(".","")
                .replace("-","")
        ;

        if (cpf.length() != 11){
            return false;
        }

        //Transformar em numero
        try {
            Double cpfDouble = Double.parseDouble(cpf);
        } catch (NumberFormatException e) {
            return false;
        }

        //Validar o CPF
        if (cpf.equals("00000000000") ||
                cpf.equals("11111111111") ||
                cpf.equals("22222222222") || cpf.equals("33333333333") ||
                cpf.equals("44444444444") || cpf.equals("55555555555") ||
                cpf.equals("66666666666") || cpf.equals("77777777777") ||
                cpf.equals("88888888888") || cpf.equals("99999999999") ||
                (cpf.length() != 11))
            return (false);
        return true;
    }
}
