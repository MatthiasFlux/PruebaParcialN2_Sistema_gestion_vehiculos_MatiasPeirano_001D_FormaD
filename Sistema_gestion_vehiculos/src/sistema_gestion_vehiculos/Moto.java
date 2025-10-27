/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_gestion_vehiculos;

/**
 *
 * @author Duoc
 */
public class Moto extends Vehiculo {
    private String tipo;
    private int cilindrada;

    public Moto(String tipo, int cilindrada, String codigo, String marca, String modelo, double precioBase, int anioFabricacion) {
        super(codigo, marca, modelo, precioBase, anioFabricacion);
        this.tipo = tipo;
        this.cilindrada = cilindrada;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
    
    @Override
    public  double ajustePrecio() {
        double ajuste = 0;
        if (tipo.equalsIgnoreCase("clasica")) {
            ajuste = precioBase * 0.15;
            precioBase = precioBase - ajuste;
            
        }
        return ajuste;
    }
    
    @Override
    public double aplicarImpuesto() {
        double aumentoImp = 0;
        if (cilindrada > 600) {
            aumentoImp = precioBase * 0.1;
            precioBase = precioBase + aumentoImp;
            
        }
        return aumentoImp;
        
    }

    @Override
    public double descuentoFeriado() {
    double descuento = 0;
        return descuento;
        
    }
    
    @Override
    public String mostrarInformacion() {
        return "Codigo: " +codigo+ "\nMarca: " +marca+ "\nModelo: " +modelo+ "\nAnio de fabricacion: " +anioFabricacion+ 
                "\nPrecioBase: $"+ precioBase+ "\nTipo: " +tipo+ "\nCilindrada (cc): " +cilindrada;
    }
}

