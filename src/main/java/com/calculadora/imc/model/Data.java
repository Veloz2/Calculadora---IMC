package com.calculadora.imc.model;
import java.util.ArrayList;
import java.util.List;

/**
 * Aqui se almacena la lista de todos los usuarios registrados en la aplicacion con un archivo JSON.
 */

public class Data{
    private List<Usuario> usuarios = new ArrayList<>();

    public List<Usuario> getUsuarios() { return usuarios; }
    public void setUsuarios(List<Usuario> usuarios) { this.usuarios = usuarios; }
}


