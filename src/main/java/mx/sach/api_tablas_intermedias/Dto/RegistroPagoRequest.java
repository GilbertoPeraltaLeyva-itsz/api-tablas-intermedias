package mx.sach.api_tablas_intermedias.Dto;

import java.time.LocalDateTime;

public class RegistroPagoRequest {
    private String referencia; // Adeudo
    private String interlocutor; // Cuenta
    private String folioPago;
    private LocalDateTime fechaPago;
    private String origenPago;
    private Integer division;

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getInterlocutor() {
        return interlocutor;
    }

    public void setInterlocutor(String interlocutor) {
        this.interlocutor = interlocutor;
    }

    public String getFolioPago() {
        return folioPago;
    }

    public void setFolioPago(String folioPago) {
        this.folioPago = folioPago;
    }

    public LocalDateTime getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getOrigenPago() {
        return origenPago;
    }

    public void setOrigenPago(String origenPago) {
        this.origenPago = origenPago;
    }

    public Integer getDivision() {
        return division;
    }

    public void setDivision(Integer division) {
        this.division = division;
    }
}
