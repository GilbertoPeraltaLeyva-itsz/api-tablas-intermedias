package mx.sach.api_tablas_intermedias.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "SIS_Cuenta")
public class SisCuenta {
    @Id
    private String interlocutor;

    private String nombre;
    private String nombre2;
    private String aPaterno;
    private String aMaterno;
    private String direccion;
    private String correoElectronico;

    private BigDecimal metrosConstruccion;
    private BigDecimal metrosTerreno;

    private LocalDateTime fechaActualizacion;
    private String estatus;

    @Lob
    private String observacion;

    public String getInterlocutor() {
        return interlocutor;
    }

    public void setInterlocutor(String interlocutor) {
        this.interlocutor = interlocutor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre2() {
        return nombre2;
    }

    public void setNombre2(String nombre2) {
        this.nombre2 = nombre2;
    }

    public String getaPaterno() {
        return aPaterno;
    }

    public void setaPaterno(String aPaterno) {
        this.aPaterno = aPaterno;
    }

    public String getaMaterno() {
        return aMaterno;
    }

    public void setaMaterno(String aMaterno) {
        this.aMaterno = aMaterno;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public BigDecimal getMetrosConstruccion() {
        return metrosConstruccion;
    }

    public void setMetrosConstruccion(BigDecimal metrosConstruccion) {
        this.metrosConstruccion = metrosConstruccion;
    }

    public BigDecimal getMetrosTerreno() {
        return metrosTerreno;
    }

    public void setMetrosTerreno(BigDecimal metrosTerreno) {
        this.metrosTerreno = metrosTerreno;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}
