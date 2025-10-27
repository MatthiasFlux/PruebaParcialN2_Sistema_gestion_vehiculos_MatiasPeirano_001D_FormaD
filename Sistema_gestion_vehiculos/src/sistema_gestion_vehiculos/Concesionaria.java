/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_gestion_vehiculos;
import java.util.ArrayList;
/**
 *
 * @author Duoc
 */
public class Concesionaria {
    
     private ArrayList<Vehiculo> listaVehiculos = new ArrayList<>();
    
    public boolean agregarVehiculo(Vehiculo registro) {
        for (Vehiculo existente:listaVehiculos){
            if (existente.getCodigo().equalsIgnoreCase(registro.getCodigo())){
              System.out.println("Ya existe un Vehiculo con el codigo: " +registro.getCodigo());
              return false;
              
            }
            
        }
        listaVehiculos.add(registro);
            
        return true;
        
    }
    
    public Vehiculo buscarVehiculo(String codigo) {
        for (Vehiculo registro:listaVehiculos) {
            if (registro.getCodigo().equalsIgnoreCase(codigo)) {
                return registro;
                
            }
        }
        return null;
        
    }
    
    public int aplicarAjusteATodos() {
        int vehiculoAjustado = 0;
        for (Vehiculo registro:listaVehiculos) {
            double seCumple = registro.ajustePrecio();
            if (seCumple > 0) {
                vehiculoAjustado = vehiculoAjustado + 1;
            }
        }
        return vehiculoAjustado;
    }
        
    public double calcularDescuentoTotal() {
        double totalDescuento = 0;
        for (Vehiculo registro:listaVehiculos) {
            totalDescuento = totalDescuento + registro.descuentoFeriado();
            
        }
        return totalDescuento;
    } 
        
    
    
}
