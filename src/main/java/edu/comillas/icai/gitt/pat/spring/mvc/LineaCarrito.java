package edu.comillas.icai.gitt.pat.spring.mvc;

public class LineaCarrito {
    private Long idCarrito;
    private Long idArticulo;
    private double precioUnitario;
    private int numeroUnidades;
    private double costeLineaArticulo;

    public LineaCarrito(Long idCarrito, Long idArticulo, double precioUnitario, int numeroUnidades) {
        this.idCarrito = idCarrito;
        this.idArticulo = idArticulo;
        this.precioUnitario = precioUnitario;
        this.numeroUnidades = numeroUnidades;
        this.costeLineaArticulo = precioUnitario * numeroUnidades;
    }

    public Long getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(Long idCarrito) {
        this.idCarrito = idCarrito;
    }

    public Long getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(Long idArticulo) {
        this.idArticulo = idArticulo;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
        this.costeLineaArticulo = precioUnitario * numeroUnidades;
    }

    public int getNumeroUnidades() {
        return numeroUnidades;
    }

    public void setNumeroUnidades(int numeroUnidades) {
        this.numeroUnidades = numeroUnidades;
        this.costeLineaArticulo = precioUnitario * numeroUnidades;
    }

    public double getCosteLineaArticulo() {
        return costeLineaArticulo;
    }
}
