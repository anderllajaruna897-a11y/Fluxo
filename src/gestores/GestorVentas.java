/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestores;

import java.util.ArrayList;
import modelos.DetalleVenta;
import modelos.Producto;
import modelos.Venta;

/**
 *
 * @author Ander
 */
public class GestorVentas {
        private ArrayList<Venta> ventas;

    public GestorVentas() {

        ventas = new ArrayList<>();
    }

    public void registrarVenta(
            Venta venta) {

        ventas.add(venta);
    }

    public Venta buscarVenta(int id) {

        for (Venta v : ventas) {

            if (v.getIdVenta() == id) {

                return v;
            }
        }

        return null;
    }
     public double calcularIngresos() {

        double total = 0;

        for (Venta v : ventas) {

            total += v.getTotal();
        }

        return total;
    }

    public void listarVentas() {

        for (Venta v : ventas) {

            System.out.println(v);
        }
    }

    public int cantidadVentas() {

        return ventas.size();
    }
    public Producto productoMasVendido(){

         Producto masVendido = null;

    int maxCantidad = 0;

    for(Venta venta : ventas){

        for(DetalleVenta detalle :
                venta.getDetalles()){

            if(detalle.getCantidad() >
                    maxCantidad){

                maxCantidad =
                        detalle.getCantidad();

                masVendido =
                        detalle.getProducto();
            }
        }
    }

    return masVendido;
    }
    public void reporteVentas(){

        System.out.println(
                "Total ventas: "
                + ventas.size()
        );

        System.out.println(
                "Ingresos: "
                + calcularIngresos()
        );
    }
    
    
}
