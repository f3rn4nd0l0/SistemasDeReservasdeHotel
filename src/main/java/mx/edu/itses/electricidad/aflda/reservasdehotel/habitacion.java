/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.reservasdehotel;

/**
 *
 * @author ferlo
 */
public class habitacion {
    
    private int nuemro;
    private String tipo;
    private double precioPorNoche;
    private String estado;

    public habitacion(int nuemro) {
        this.nuemro = nuemro;
    }

    public habitacion(int nuemro, String tipo) {
        this.nuemro = nuemro;
        this.tipo = tipo;
    }

    public habitacion(int nuemro, String tipo, double precioPorNoche) {
        this.nuemro = nuemro;
        this.tipo = tipo;
        this.precioPorNoche = precioPorNoche;
    }

    public habitacion(int nuemro, String tipo, double precioPorNoche, String estado) {
        this.nuemro = nuemro;
        this.tipo = tipo;
        this.precioPorNoche = precioPorNoche;
        this.estado = estado;
    }
    
    

    public int getNuemro() {
        return nuemro;
    }

    public void setNuemro(int nuemro) {
        this.nuemro = nuemro;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "habitacion{" + "nuemro=" + nuemro + ", tipo=" + tipo + ", precioPorNoche=" + precioPorNoche + ", estado=" + estado + '}';
    }
    
    
    
    
    

    
}
