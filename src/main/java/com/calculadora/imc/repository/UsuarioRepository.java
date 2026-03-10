package com.calculadora.imc.repository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.calculadora.imc.model.Data;
import com.calculadora.imc.model.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
/**
 * Aqui se gestiona el archivo JSON como base de datos
 * 
 */
@Repository
public class UsuarioRepository {

    @Value("${app.data.file}")
    private String dataFile;

    private final ObjectMapper mapper;

    public UsuarioRepository() {
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    // ---- Leer todos los usuarios desde archivo ----

    public List<Usuario> findAll() {
        File file = new File(dataFile);
        if (!file.exists()) return new java.util.ArrayList<>();
        try {
            return mapper.readValue(file, Data.class).getUsuarios();
        } catch (IOException e) {
            return new java.util.ArrayList<>();
        }
    }

    // ---- Buscar por username ----
    public Optional<Usuario> findByUser(String user) {
        return findAll().stream()
                .filter(u -> u.getUser().equals(user))
                .findFirst();
    }

    // ---- Guardar (inserta o actualiza) ----
    public void save(Usuario usuario) {
        List<Usuario> lista = findAll();
        boolean existe = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getUser().equals(usuario.getUser())) {
                lista.set(i, usuario);
                existe = true;
                break;
            }
        }
        if (!existe) lista.add(usuario);
        escribir(lista);
    }

    // ── Escribir lista completa al archivo ----

    private void escribir(List<Usuario> lista) {
        Data store = new Data();
        store.setUsuarios(lista);
        try {
            mapper.writeValue(new File(dataFile), store);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar datos: " + e.getMessage());
        }
    }
}
