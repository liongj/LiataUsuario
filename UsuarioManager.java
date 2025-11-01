package com.ejemplo.registrousuarios;


import java.util.ArrayList;
import java.util.List;

public class UsuarioManager {
    private static UsuarioManager instance;
    private List<Usuario> listaUsuarios;

    private UsuarioManager() {
        listaUsuarios = new ArrayList<>();
    }

    public static UsuarioManager getInstance() {
        if (instance == null) {
            instance = new UsuarioManager();
        }
        return instance;
    }

    public void agregarUsuario(Usuario usuario) {
        listaUsuarios.add(usuario);
    }

    public List<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }
}
