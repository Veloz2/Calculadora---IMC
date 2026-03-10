package com.calculadora.imc.controller;
import com.calculadora.imc.model.IMC;
import com.calculadora.imc.model.Usuario;
import com.calculadora.imc.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

/**
 * Recibe el nombre del usuario, lo busca en la base de datos y si existe,
 * devuelve la lista de los calculos anteriores de IMC que registro el usuario.
 * De lo contrario muestra un error. 
 * 
 */
@RestController
@RequestMapping("/api")
public class Historial{

    @Autowired
    private UsuarioRepository usuarioRepository;

    // GET /api/historial/{user}
    @GetMapping("/historial/{user}")
    public ResponseEntity<?> historial(@PathVariable String user) {
        Optional<Usuario> found = usuarioRepository.findByUser(user);

        if (found.isEmpty()) {
            return ResponseEntity.status(404)
                    .body(new ErrorResponse("Usuario '" + user + "' no encontrado."));
        }

        List<IMC> historial = found.get().getHistorial();
        return ResponseEntity.ok(historial);
    }

    // ---- Clase interna para respuestas de error ----
    record ErrorResponse(String error) {}
}
