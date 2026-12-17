package com.tienditadonpepe.util;

/** Regla de negocio incumplida; el mensaje se muestra al usuario. */
public class NegocioException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public NegocioException(String mensaje) {
        super(mensaje);
    }
}
