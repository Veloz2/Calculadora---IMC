package com.calculadora.imc.service;
import com.calculadora.imc.model.Usuario;
import com.calculadora.imc.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    public boolean existeUsuario(String user) {
        return repo.findByUser(user).isPresent();
    }

    public void registrar(Usuario usuario) {
        repo.save(usuario);
    }

    public Optional<Usuario> login(String user, String password) {
        return repo.findByUser(user)
                .filter(u -> u.getPassword().equals(password));
    }
}
