/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PERSONA;

public class MainPersona {
    public static void main(String[] args) throws Exception {
        try
        {
            PERSONA p1=new PERSONA("juan",-50);
            p1.mostrar();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        
                
    }
}
