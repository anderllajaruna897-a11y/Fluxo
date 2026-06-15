/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestores;

import java.util.ArrayList;
import modelos.Proveedor;

/**
 *
 * @author Ander
 */
public class GestorProveedor {
     private ArrayList<Proveedor>
            proveedores;

    public GestorProveedor(){

        proveedores =
                new ArrayList<>();
    }

    public void registrarProveedor(
            Proveedor p){

        proveedores.add(p);
    }

    public void listarProveedores(){

        for(Proveedor p :
                proveedores){

            System.out.println(p);
        }
    }
}
