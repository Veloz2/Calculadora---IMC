package com.calculadora.imc.controller;
import com.calculadora.imc.model.Usuario;
import com.calculadora.imc.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

/**
 * Aqui se dirige al login
 * Get / Registro: muestra el formulario de registro
 * Post / Registro: Valida los datos de los nuevos usuarios (edad, altura y username unico)
 *                  Si todo esta bien, redirige a la vista de login con un mensaje de exito.
 * 
 * Get / Login: Muestra el formulario de inicio de sesion.
 * Post / Login: Verifica credenciales mediante el UsuarioService; revisa que sean validas y
 *                las guarda en el objeto Usuario y redirige a menu. En caso de un error, devuelve un mensaje 
 * 
 *  Get / Logout: Invalida la sesion activa y redirige a login.
 */
@Controller
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // ── Raíz → redirige a login ----

    @GetMapping("/")
    public String raiz() {
        return "redirect:/login";
    }

    // ── Registro ----

    @GetMapping("/registro")
    public String mostrarRegistro() {
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(
            @RequestParam String nombre,
            @RequestParam int edad,
            @RequestParam String sexo,
            @RequestParam double altura,
            @RequestParam String user,
            @RequestParam String password,
            Model model) {

        if (edad < 15) {
            model.addAttribute("error", "La edad mínima es 15 años.");
            return "registro";
        }
        if (altura < 1.0 || altura > 2.5) {
            model.addAttribute("error", "La estatura debe estar entre 1.00m y 2.50m.");
            return "registro";
        }
        if (usuarioService.existeUsuario(user)) {
            model.addAttribute("error", "Ese nombre de usuario ya existe.");
            return "registro";
        }

        usuarioService.registrar(new Usuario(nombre, edad, sexo, altura, user, password));
        model.addAttribute("mensaje", "Cuenta creada exitosamente. Ahora inicia sesión.");
        return "login";
    }

    // ---- Login ----
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String user,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        Optional<Usuario> encontrado = usuarioService.login(user, password);
        if (encontrado.isEmpty()) {
            model.addAttribute("error", "Usuario o contraseña incorrectos.");
            return "login";
        }

        session.setAttribute("usuario", encontrado.get());
        return "redirect:/menu";
    }

    // ---- Logout ----

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
