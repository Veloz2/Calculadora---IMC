package com.calculadora.imc.model;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;
/**
 *  Aqui se encuentra el calculo individual de IMC.
 *  Se almacena el peso, el valor del IMC, la fecha y hora del calculo.
 *  Ademas se clasifica de la siguiente forma:
 *  - Bajo peso   IMC < 18.5
 *  - Peso normal - 18.5 ≤ IMC < 25.0
 *  - Sobrepeso - 25.0 ≤ IMC < 30.0
 *  - Obesidad   - IMC ≥ 30.0
 */
public class IMC {

    private double peso;
    private double resultado;

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime fecha;

    public IMC() {}

    public IMC(double peso, double resultado, LocalDateTime fecha) {
        this.peso = peso;
        this.resultado = resultado;
        this.fecha = fecha;
    }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getResultado() { return resultado; }
    public void setResultado(double resultado) { this.resultado = resultado; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public String getCategoria() {
        if (resultado < 18.5) return "Bajo peso";
        else if (resultado < 25.0) return "Peso normal";
        else if (resultado < 30.0) return "Sobrepeso";
        else return "Obesidad";
    }
}

