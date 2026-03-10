package com.calculadora.imc.service;

import com.calculadora.imc.repository.UsuarioRepository;
import com.calculadora.imc.model.Usuario;
import com.calculadora.imc.model.IMC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class IMCService {

    @Autowired
    private UsuarioRepository repo;

    public IMC calcular(Usuario usuario, double peso) {
        double resultado = peso / (usuario.getAltura() * usuario.getAltura());
        IMC registro = new IMC(peso, resultado, LocalDateTime.now());

        usuario.agregarIMC(registro);
        repo.save(usuario); // persiste en archivo

        return registro;
    }
}