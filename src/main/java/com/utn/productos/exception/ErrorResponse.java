package com.utn.productos.exception;

import java.time.LocalDateTime;

public class ErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String mensaje;
    private String ruta;

    public ErrorResponse() {
    }

    public ErrorResponse(LocalDateTime timestamp, int status, String mensaje, String ruta) {
        this.timestamp = timestamp;
        this.status = status;
        this.mensaje = mensaje;
        this.ruta = ruta;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getRuta() {
        return ruta;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }
}
