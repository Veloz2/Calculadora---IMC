package com.calculadora.imc.model;
import java.util.ArrayList;
import java.util.List;
/**
 * Aqui se guardan los datos del usuario
 */
public class Usuario {
    private String username;
    private int edad;
    private String sexo;
    private double altura;
    private String user;
    private String password;
    private List<IMC> historialIMC;
    
    public Usuario(){
        }
    public Usuario(String username, int edad, String sexo, double altura, String user, String password){
            this.username = username;
            this.edad = edad;
            this.sexo = sexo;
            this.altura = altura;
            this.user = user;
            this.password = password;
            this.historialIMC = new ArrayList<>();
            
    }
    
    //Get and Set
    public String getUserName(){ return username; }
    public void setUserName(String userName){this.username = userName;}
        
    public int getEdad(){ return edad; }
    public void setEdad(int edad){this.edad = edad;}
        
    public String getSexo(){ return sexo; }
    public void setSexo(String sexo){this.sexo = sexo;}
    
    public double getAltura(){ return altura; }
    public void setAltura(double altura){this.altura = altura;}
    
    public String getUser(){ return user; }
    public void setUser(String user){this.user = user;}
    
    public String getPassword(){ return password; }
    public void setPassword(String password){this.password = password;}
    
    public List<IMC> getHistorial() { return historialIMC; }
    public void setHistorial(List<IMC> historial) { this.historialIMC = historial; }
    public void agregarIMC(IMC imc) { this.historialIMC.add(imc); }
}
