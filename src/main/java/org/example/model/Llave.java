package org.example.model;

import java.util.List;
/**
 *
 * Esta clase ...
 *
 * @Author: Alejandro Betanzos Álvarez
 * @Versión: 2026, 01
 */

public class Llave {
    private String idLlave;
    private String zona;
    private int copiaNumero;
    private boolean disponible;
    private List<String> permisos;

    public Llave(String idLlave, String zona, int copiaNumero, boolean disponible, List<String> permisos) {
        this.idLlave = idLlave;
        this.zona = zona;
        this.copiaNumero = copiaNumero;
        this.disponible = disponible;
        this.permisos = permisos;
    }

    public String getIdLlave() {
        return idLlave;
    }

    public void setIdLlave(String idLlave) {
        this.idLlave = idLlave;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public int getCopiaNumero() {
        return copiaNumero;
    }

    public void setCopiaNumero(int copiaNumero) {
        this.copiaNumero = copiaNumero;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public List<String> getPermisos() {
        return permisos;
    }

    public void setPermisos(List<String> permisos) {
        this.permisos = permisos;
    }
}