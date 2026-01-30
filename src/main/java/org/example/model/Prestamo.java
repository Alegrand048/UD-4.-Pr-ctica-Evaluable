package org.example.model;

import java.util.Date;

/**
 *
 * Esta clase ...
 *
 * @Author: Alejandro Betanzos Álvarez
 * @Versión: 2026, 01
 */

public class Prestamo {
    private String idLlave;
    private String empleado;
    private Date fechaSalida;
    private boolean devuelta;

    public Prestamo(String idLlave, String empleado, Date fechaSalida, boolean devuelta) {
        this.idLlave = idLlave;
        this.empleado = empleado;
        this.fechaSalida = fechaSalida;
        this.devuelta = devuelta;
    }

    public String getIdLlave() {
        return idLlave;
    }

    public void setIdLlave(String idLlave) {
        this.idLlave = idLlave;
    }

    public String getEmpleado() {
        return empleado;
    }

    public void setEmpleado(String empleado) {
        this.empleado = empleado;
    }

    public Date getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(Date fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public boolean isDevuelta() {
        return devuelta;
    }

    public void setDevuelta(boolean devuelta) {
        this.devuelta = devuelta;
    }
}
