/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestores;

import java.util.ArrayList;
import modelos.MovimientoInventario;
import modelos.Producto;

/**
 *
 * @author Ander
 */
public class GestorInventario {
    
     private ArrayList<Producto> productos;
     private ArrayList<MovimientoInventario> movimientos;

    public GestorInventario() {

        productos = new ArrayList<>();
        movimientos = new ArrayList<>();
    }

    public void registrarProducto(
            Producto producto) {

        productos.add(producto);
    }

    public Producto buscarProducto(
            String codigo) {

        for (Producto p : productos) {

            if (p.getCodigo()
                    .equalsIgnoreCase(codigo)) {

                return p;
            }
        }
    return null;
    }
    
    public Producto buscarProducto(int id) {

    for (Producto p : productos) {

        if (p.getIdProducto() == id) {

            return p;
        }
    }

    return null;
    }

    public void listarProductos() {

        for (Producto p : productos) {

            System.out.println(p);
        }
    }
    public void actualizarPrecio(
            String codigo,
            double nuevoPrecio){

        Producto p = buscarProducto(codigo);

        if(p != null){
            p.actualizarPrecio(nuevoPrecio);
        }
    }
    

    public int cantidadProductos() {

        return productos.size();
    }
    public ArrayList<Producto> getProductos() {
    return productos;
    
    
     }
    
    public void salidaProducto(
            String codigo,
            int cantidad){

        Producto p =
                buscarProducto(codigo);

        if(p != null){

            p.setStock(
                    p.getStock()
                    - cantidad
            );

            movimientos.add(
                    new MovimientoInventario(
                            "SALIDA",
                            p,
                            cantidad
                    )
            );
        }
    }
   
   
    public boolean existeCodigo(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    public boolean existeCodigoOtroProducto(String codigo, int idProducto) {
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)
                    && p.getIdProducto() != idProducto) {
                return true;
            }
        }
        return false;
    }
    
    public boolean modificarProducto(Producto productoModificado) {
        for (int i = 0; i < productos.size(); i++) {

            if (productos.get(i).getIdProducto()
                    == productoModificado.getIdProducto()) {

                productos.set(i, productoModificado);
                return true;
            }
        }

        return false;
    }

    
}
