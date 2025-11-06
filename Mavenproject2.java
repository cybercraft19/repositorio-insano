/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject2;

import javax.swing.JOptionPane;

/**
 *
 * @author nadie
 */
public class Mavenproject2 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        var a = 1;
        var b = 2;
        var c = 3;
        var d = 4;
        String usuario = "camilo";
        String contraseña = "esotilin";
        String usuario2;
        String contraseña2 ;
        
        
  
        
        
        usuario2 =  JOptionPane.showInputDialog(null,"ingrese su usuario");
        contraseña2 = JOptionPane.showInputDialog(null,"ingrese su contraseña");
        
        if ((usuario.equals(usuario2) && contraseña.equals(contraseña2)))
        {
            JOptionPane.showMessageDialog(null,"bienvenido manito: " + usuario);
        }
        else
        {
            JOptionPane.showMessageDialog(null,"usuario o contraseña incorrecta manito");
        }
        
        System.out.println(usuario.equals(usuario2) );
        System.out.println(contraseña.equals(contraseña2) );
       
        
    }
}
