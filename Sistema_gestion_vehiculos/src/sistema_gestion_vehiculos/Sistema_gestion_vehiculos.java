/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema_gestion_vehiculos;

import java.util.Scanner;

/**
 *
 * @author Duoc
 */
public class Sistema_gestion_vehiculos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Concesionaria concesionaria = new Concesionaria();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        
        while(!salir){
        System.out.println("        LA TUERCA LOCA");
        System.out.println("1.	Ingresar Vehiculo: ");
        System.out.println("2.	Mostrar Informacion: ");
        System.out.println("3.	Aplicar Ajuste de Precio: ");
        System.out.println("4.	Aplicar Impuesto: ");
        System.out.println("5.	Salir...");
        System.out.print("Seleccione una opcion: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        
        switch(opcion) {

                case 1:
                    System.out.print("Ingrese tipo de Vehiculo (Moto o Auto): ");
                    String clase = sc.nextLine();

                    System.out.println("Ingrese codigo de vehiculo: ");
                    String codigo = sc.nextLine();
                    
                    System.out.println("Ingrese marca del vehiculo: ");
                    String marca = sc.nextLine();
                    
                    System.out.println("Ingrese modelo del vehiculo: ");
                    String modelo = sc.nextLine();
                    
                    System.out.println("Ingrese anio de fabricacion: ");
                    int anioFabricacion = sc.nextInt();
                    sc.nextLine();
                    
                    System.out.print("Ingrese Precio base: ");
                    double precioBase = sc.nextDouble();
                    sc.nextLine();
 
                    if (clase.equalsIgnoreCase("Moto")) {
                        System.out.print("Ingrese tipo (Clasica o Deportiva): ");
                        String tipo = sc.nextLine();
                        
                        System.out.print("Ingrese cilindrada: ");
                        int cilindrada = sc.nextInt();
                        sc.nextLine();
                        
                        concesionaria.agregarVehiculo(new Moto(tipo, cilindrada, codigo, marca, modelo, precioBase, anioFabricacion) {});
                        
                    }
                    else if (clase.equalsIgnoreCase("Auto")) {
                        System.out.print("Ingrese carroceria: ");
                        String carroceria = sc.nextLine();
                        
                        System.out.print("Ingrese puertas: ");
                        int puertas = sc.nextInt();
                        sc.nextLine();
                        
                        concesionaria.agregarVehiculo(new Auto(carroceria, puertas, codigo, marca, modelo, precioBase, anioFabricacion));
                    } 
                    else {
                        System.out.println("Tipo de vehiculo no valido");
                    }
                    break;
                
                case 2:
                    System.out.print("Ingrese el codigo del vehiculo a mostrar: ");
                    String codBuscar = sc.nextLine();
                    Vehiculo registro = concesionaria.buscarVehiculo(codBuscar);
                    
                    if (registro == null) {//System.out.println
                        System.out.println("Aun no se registran vehiculos");
                        break;
                    }
                    
                    if (registro != null) { 
                        System.out.println(registro.mostrarInformacion());
                        
                    }
                    else {
                        System.out.println("El registro no se encuentra");
                        
                    }
                    break;
                    
                case 3:
                    int ajusteATodos = concesionaria.aplicarAjusteATodos();
                    System.out.println("Se aplico ajuste de precio a: "+ajusteATodos+ " vehiculos");
                    
                    break;
                    
                case 4: //Se calcula ahorro total segun enunciado de la prueba
                    double descuentoTotal = concesionaria.calcularDescuentoTotal();
                    System.out.println("Total de dinero ahorrado: "+ descuentoTotal);
                    
                    break;
                    
                case 5:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    
                    break;
                    
                default:
                    System.out.println("Opcion no valida");
                    
                    break;
                    
        }            
                    
    }
    
}
}
