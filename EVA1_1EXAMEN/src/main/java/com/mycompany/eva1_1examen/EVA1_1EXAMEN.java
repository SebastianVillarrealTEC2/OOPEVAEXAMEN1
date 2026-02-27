/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_1examen;

/**
 *
 * @author bisonte
 */
public class EVA1_1EXAMEN {

    public static void main(String[] args) {
        TestCovid perso =new TestCovid();
        perso.ImprimirDatos();
        
        TestCovid perso1 = new TestCovid();
        perso1.setEdad(60);
        perso1.setEnfermedad(true);
        perso1.setPeso(73);
        perso1.setEstatura(177);
        perso1.calcularIMC(73, 177);
       perso1.ImprimirDatos();
      
    }
}
