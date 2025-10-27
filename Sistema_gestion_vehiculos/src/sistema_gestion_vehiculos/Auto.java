/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_gestion_vehiculos;

/**
 *
 * @author Duoc
 */
public class Auto extends Vehiculo {
    
        private String carroceria;
        private int puertas;

    public Auto(String carroceria, int puertas, String codigo, String marca, String modelo, double precioBase, int anioFabricacion) {
        super(codigo, marca, modelo, precioBase, anioFabricacion);
        this.carroceria = carroceria;
        this.puertas = puertas;
    }

    public String getCarroceria() {
        return carroceria;
    }

    public int getPuertas() {
        return puertas;
    }

    public void setCarroceria(String carroceria) {
        this.carroceria = carroceria;
    }

    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }
        
    @Override
    public double aplicarImpuesto() {
        double aumentoImp = 0;
        if (carroceria.equalsIgnoreCase("SUV")){
            aumentoImp = precioBase * 0.1;
            precioBase = precioBase + aumentoImp;
        }
        return aumentoImp;
        
    }
    
    @Override
    public  double ajustePrecio() {
        return 0;
        
    }
    
    @Override
    public double descuentoFeriado() {
    double descuento = 0;
        if (marca.equalsIgnoreCase("Ford") && carroceria.equalsIgnoreCase("SUV")) {
            descuento = precioBase * DTO;
            
        }
        return descuento;
        
    }
    
    @Override
    public String mostrarInformacion() {
        return "Codigo: " +codigo+ "\nMarca: " +marca+ "\nModelo: " +modelo+ "\nAnio de fabricacion: " +anioFabricacion+ 
                "\nPrecioBase: $"+ precioBase+ "\nCarroceria: " +carroceria+ "\nPuertas: " +puertas;
    }
}
