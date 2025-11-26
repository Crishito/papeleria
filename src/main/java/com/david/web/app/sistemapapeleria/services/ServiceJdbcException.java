package com.david.web.app.sistemapapeleria.services;

public class ServiceJdbcException extends RuntimeException{
    //implemento un constructor, que invoca al constructor padre y recibe un parametro.
    //de tipo string llamado mensaje.
    public ServiceJdbcException(String message){
        //llamamos al constructor padre, para mostrar el mensaje.
        super(message);
    }
    //implemento un constructor que recibe dos parametros de tipo string, message y tambien la causa del error.
    public ServiceJdbcException(String message, Throwable cause){
        super(message, cause);
    }
}
