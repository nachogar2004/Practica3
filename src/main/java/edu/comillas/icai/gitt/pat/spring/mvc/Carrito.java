package edu.comillas.icai.gitt.pat.spring.mvc;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private Long idCarrito;
    private Long idUsuario;
    private String correoUsuario;
    private double totalPrecio;
    private List<LineaCarrito> lineas;

    public Carrito(Long idCarrito, Long idUsuario, String correoUsuario) {
        this.idCarrito = idCarrito;
        this.idUsuario = idUsuario;
        this.correoUsuario = correoUsuario;
        this.lineas = new ArrayList<>();
        this.totalPrecio = 0.0;
    }

    public Long getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(Long idCarrito) {
        this.idCarrito = idCarrito;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getCorreoUsuario() {
        return correoUsuario;
    }

    public void setCorreoUsuario(String correoUsuario) {
        this.correoUsuario = correoUsuario;
    }

    public double getTotalPrecio() {
        return totalPrecio;
    }

    public void setTotalPrecio(double totalPrecio) {
        this.totalPrecio = totalPrecio;
    }

    public List<LineaCarrito> getLineas() {
        return lineas;
    }

    public void setLineas(List<LineaCarrito> lineas) {
        this.lineas = lineas;
    }

    public void addLinea(LineaCarrito linea) {
        this.lineas.add(linea);
        this.totalPrecio += linea.getCosteLineaArticulo();
    }

    public void removeLinea(Long idArticulo) {
        lineas.removeIf(linea -> {
            boolean match = linea.getIdArticulo().equals(idArticulo);
            if (match) totalPrecio -= linea.getCosteLineaArticulo();
            return match;
        });
    }
}
