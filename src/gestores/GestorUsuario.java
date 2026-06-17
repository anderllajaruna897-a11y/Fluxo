/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestores;

import java.util.ArrayList;
import modelos.Usuario;

/**
 *
 * @author Ander
 */
public class GestorUsuario {
    private ArrayList<Usuario> usuarios;

    public GestorUsuario() {
        usuarios = new ArrayList<>();
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }
    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public Usuario buscarUsuario(int id) {

        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }

        return null;
    }

    public void listarUsuarios() {
        for(Usuario u : usuarios) {
            System.out.println(u);
        }
    }
    
    public boolean modificarUsuario(Usuario usuarioModificado) {

    for (int i = 0; i < usuarios.size(); i++) {

        if (usuarios.get(i).getId()
                == usuarioModificado.getId()) {

            usuarios.set(i, usuarioModificado);
            return true;
        }
    }
        return false;
    }
    
}
