/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.reservasdehotel;

/**
 *
 * @author ferlo
 */
class reserva {
    
    private String nombrehuesped;
    private String fechadeentrada;
    private String fechadesalida;
    private String numero;

    public reserva(String nombrehuesped) {
        this.nombrehuesped = nombrehuesped;
    }

    public reserva(String nombrehuesped, String fechadeentrada) {
        this.nombrehuesped = nombrehuesped;
        this.fechadeentrada = fechadeentrada;
    }

    public reserva(String nombrehuesped, String fechadeentrada, String fechadesalida) {
        this.nombrehuesped = nombrehuesped;
        this.fechadeentrada = fechadeentrada;
        this.fechadesalida = fechadesalida;
    }

    public reserva(String nombrehuesped, String fechadeentrada, String fechadesalida, String numero) {
        this.nombrehuesped = nombrehuesped;
        this.fechadeentrada = fechadeentrada;
        this.fechadesalida = fechadesalida;
        this.numero = numero;
    }
    
    
    

    public String getNombrehuesped() {
        return nombrehuesped;
    }

    public void setNombrehuesped(String nombrehuesped) {
        this.nombrehuesped = nombrehuesped;
    }

    public String getFechadeentrada() {
        return fechadeentrada;
    }

    public void setFechadeentrada(String fechadeentrada) {
        this.fechadeentrada = fechadeentrada;
    }

    public String getFechadesalida() {
        return fechadesalida;
    }

    public void setFechadesalida(String fechadesalida) {
        this.fechadesalida = fechadesalida;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "reserva{" + "nombrehuesped=" + nombrehuesped + ", fechadeentrada=" + fechadeentrada + ", fechadesalida=" + fechadesalida + ", numero=" + numero + '}';
    }
    
    
    
    
    
}
