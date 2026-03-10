package com.calculadora.imc.controller;
import com.calculadora.imc.model.IMC;
import com.calculadora.imc.model.Usuario;
import com.calculadora.imc.service.IMCService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
/**
 * Esta funcion gestiona tres movimientos que hace el usuario 
 * - Get / Menu: muestra el menu principal y redirige a login
 * - Post / Calcular: Recibe el peso, valida que este entre los parametros establecidos (20 a 300 kg).
 *                    delega el calculo a IMC Service, actualiza la sesion y redirige a la vista de resultado
 *  - Get / Historial: Muestra el historial de los calculos del usuario en sesion.
 * 
 */
@Controller
public class IMCController {

    @Autowired
    private IMCService imcService;

    // ---- Menú principal ----
    @GetMapping("/menu")
    public String menu(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) return "redirect:/login";
        model.addAttribute("usuario", usuario);
        return "menu";
    }

    // ---- Calcular IMC ----

    @PostMapping("/calcular")
    public String calcular(
            @RequestParam double peso,
            HttpSession session,
            Model model) {

        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) return "redirect:/login";

        if (peso < 20 || peso > 300) {
            model.addAttribute("error", "El peso debe estar entre 20 kg y 300 kg.");
            model.addAttribute("usuario", usuario);
            return "menu";
        }

        IMC registro = imcService.calcular(usuario, peso);

        // Actualizar sesión con el objeto ya modificado
        session.setAttribute("usuario", usuario);

        model.addAttribute("registro", registro);
        model.addAttribute("usuario", usuario);
        return "resultado";
    }

    // ---- Historial ----

    @GetMapping("/historial")
    public String historial(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) return "redirect:/login";
        model.addAttribute("usuario", usuario);
        return "historial";
    }
}
