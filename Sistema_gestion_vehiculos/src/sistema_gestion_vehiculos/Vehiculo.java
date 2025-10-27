/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_gestion_vehiculos;

/**
 *
 * @author Duoc
 */
public abstract class Vehiculo implements PromEspecial {
    
    protected String codigo, marca, modelo;
    protected  double precioBase;
    protected int anioFabricacion;

    public Vehiculo(String codigo, String marca, String modelo, double precioBase, int anioFabricacion) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.precioBase = precioBase;
        this.anioFabricacion = anioFabricacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public static double getDTO() {
        return DTO;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }
    
    public abstract double ajustePrecio();
    
    public abstract double aplicarImpuesto();
    
    public abstract String mostrarInformacion();
    
    
}
