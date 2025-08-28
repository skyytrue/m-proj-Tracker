package kz.bitlab.myproject.dto;

import org.antlr.v4.runtime.misc.NotNull;

public record UserRegisterDTO (

        String username,
        String password,
        String email,
        String rePassword
){
}
