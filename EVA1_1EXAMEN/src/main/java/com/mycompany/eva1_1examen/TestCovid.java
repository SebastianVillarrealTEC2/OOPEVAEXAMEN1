/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eva1_1examen;

/**
 *
 * @author bisonte
 */
public class TestCovid {
    //atributos
    private int edad;
    private boolean enfermedad;
    private double peso;
    private int estatura;
    private double imc;
    
    //cons defa
    public TestCovid() {
        this.edad = 0;
        this.enfermedad = false;
        this.peso = 0.0;
        this.estatura = 0;
        this.imc= 0;

    }
    //const parametros
    public TestCovid(int edad, boolean enfermedad, double peso, int estatura) {
        this.edad = edad;
        this.enfermedad = enfermedad;
        this.peso = peso;
        this.estatura = estatura;
    }
    
//set y gets
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public  boolean getEnfermedad() {
        return enfermedad;
    }
    public void setEnfermedad( boolean enfermedad) {
        this.enfermedad = enfermedad;
    }
    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }
    public int getEstatura() {
        return estatura;
    }
    public void setEstatura(int estatura) {
        this.estatura = estatura;
    }
    
    public void calcularPersonaRiesgo(double valor){
        //crear cadena "persona de riesgo" o "perosna sin riegos"
        //variable booleana
        enfermedad= !enfermedad;
        if (enfermedad) {
            
        } else {
            System.out.println("No riesgo");
        }
        
    }
        //riesgo si = edad >65
        //enfermedad cronica si
        //IMC >=30
        
        //peso / estatura*estaura
        //aqui debo usar el metodo de calcular imc 
         public double  calcularIMC (int peso, int estatura){
        return peso/ estatura*estatura;
      }
    
        
    public void ImprimirDatos(){
        System.out.println("DATOS PERSONA");
        System.out.println("Tu edad: " +  edad);
        System.out.println("Tienes una enfermedad cronica" +  enfermedad);
        System.out.println("Peso: "+ peso);
        System.out.println("Estatura" + estatura);
        
        System.out.println("IMC de:");
    }
    }
    
      
      
     
    
    
    


 