/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.reservasdehotel;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class ReservasdeHotel {

    public static void main(String[] args) {
        
        int option = 0;
        ArrayList<habitacion> hotel = new ArrayList<>();
        ArrayList<reserva> hotelreser = new ArrayList<>();
        Scanner sc = new Scanner (System.in);
        
        while(option != 7){
            System.out.println("Opción 1: Agregar habitación");
            System.out.println("Opción 2: Registrar reserva");
            System.out.println("Opción 3: Cancelar reserva");
            System.out.println("Opción 4: Listar habitaciones disponibles");
            System.out.println("Opción 5: Buscar reserva");
            System.out.println("Opción 6: Calcular total de reserva");
            System.out.println("Opción 7: Salir");
            
            try{
                option = sc.nextInt();
            }catch(Exception e){
                System.out.println("Error!!!, no es valido");
                sc.nextLine();
            }
            
            switch(option){
                
                case 1://Agregar habitacion
                    
                    int numero;
                    while(true){
                        try{
                            System.out.println("Ingresa el numero de habitacion: ");
                            numero = sc.nextInt();
                            if (numero <= 0) {
                                System.out.println("Ingresa el numero correctamente");
                                continue;
                            }
                            break;
                        }catch(Exception e){
                            System.out.println("Se necesita ingresar el dato correctamente");
                            sc.nextLine();
                        }
                    }
                    
                    double precio;
                    while(true){
                        try{
                            System.out.println("Ingresa el precio de la habitacion por noche");
                            precio = sc.nextDouble();
                            if(precio <= 0){
                                System.out.println("Ingrese correctamente el precio:");
                                continue;
                            }
                            break;
                        }catch(Exception e){
                            System.out.println("Se necesita el dato correctamente");
                            sc.nextLine();
                        }
                    }
                    
                    System.out.println("Ingrese si la habitación esta ocupada o disponible (disponible o ocupada)");
                    String ocu = sc.next();
                    
                    System.out.println("Ingrese el tipo de habitación que quiere (individual, doble, suit)");
                    String tip = sc.next();
                    
                    habitacion habitaci = new habitacion(numero, tip, precio,  ocu);
                    hotel.add(habitaci);
                    System.out.println("Se agrego con exito la habitacion");
   
                    
                    
                    break;
                    
                    
                case 2://Registrar reserva
                    
                    System.out.println("Ingresa el nombre del huesped: ");
                    String nombre = sc.next();
                    
                    System.out.println("Ingresa la fecha de entrada: ");
                    String entrada = sc.next();
                    
                    System.out.println("Ingresa la fecha de salida: ");
                    String salida = sc.next();
                    
                    System.out.println("Ingresa el numero de la habitación: ");
                    String numer = sc.next();

                    
                    reserva Reserva = new reserva(nombre, entrada, salida, numer);
                    hotelreser.add(Reserva);
                    System.out.println("Felicidades!!! se ha hecho la reserva!!");
                    
                    
                    break;
                    
                    
                    
                case 3://Cancelar reserva
                    
                    if(hotelreser.isEmpty()){
                        System.out.println("No hay reservas");
                        
                    }
                    
                    System.out.println("Ingresa el nombre del huesped o numero de habitacion que desea cancelar la reserva");
                    String cancelareserva = sc.next();
                    
                    boolean cancelar = false;
                    for (int i = 0; i < hotelreser.size(); i++) {
                        if (hotelreser.get(i).getNombrehuesped().equalsIgnoreCase(cancelareserva) || hotelreser.get(i).getNumero().equalsIgnoreCase(cancelareserva)) {
                            hotelreser.remove(i);
                            System.out.println("Reservación cancelada");
                            cancelar = true;
                        }
                    }
                    
                    if(!cancelar){
                        System.out.println("No es posible reservar");
                        
                    }
                    
                    
                    
                    break;
                    
                    
                    
                case 4://Listar habitaciones disponibles
                    
                    if(hotel.isEmpty()){
                        System.out.println("No hay habitaciones");
                        break;
                    }
                    
                    System.out.println("Le mostraremos una lista que muestre las habitaciones disponibles");
                    
                    
                    for (habitacion hh : hotel) {
                        if(hh.getEstado().equals("disponible")){
                            hotel.add(hh);
                            System.out.println(hh.toString());
                            }
                        
                    }
                    
                    
                    break;
                    
                    
                case 5://Buscar reserva
                    if(hotelreser.isEmpty()){
                        System.out.println("No hay reservas");
                    }
                    
                    System.out.println("Escribe el nombre del huesped para encontrar su reserva");
                    String buscareserva = sc.next();
                    
                    boolean buscar = false;
                    for(reserva r : hotelreser){
                        if(r.getNombrehuesped().equalsIgnoreCase(buscareserva)){
                            System.out.println("Se encontro la reserva del huesped:");
                            System.out.println("Nombre: " + r.getNombrehuesped());
                            System.out.println("Fecha de entrada: " + r.getFechadeentrada());
                            System.out.println("Fecha de salida: " + r.getFechadesalida());
                            System.out.println("número: " + r.getNumero());
                            buscar = true;
                            break;
                        }
                    }
                    
                    if(!buscar){
                        System.out.println("No hay información de ese huesped");
                    }
                    
                    break;
                    
                    
                case 6://Calcular total de reserva
                    if(hotel.isEmpty()){
                        System.out.println("No hay habitaciones");
                    }
                    
                    System.out.println("Mostrar total de reserva");
                    
                    int total = 0;
                    for (habitacion hhh : hotel) {
                        total += hhh.getPrecioPorNoche();
                    }
                    System.out.println("Total de precio en reservas: " + total);
                    
                    
                    break;
                    
                    
                    
                case 7://Salir
                    
                    System.out.println("Adios (Saliendo del programa)");
                    
                    break;
                    
                    
                    
                default:
                    
                    System.out.println("Opcion no valida...");
                    
                
                
            }
            
            
            
        }
    }
}
