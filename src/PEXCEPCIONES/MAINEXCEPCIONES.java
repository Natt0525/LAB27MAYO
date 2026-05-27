
package PEXCEPCIONES;

import java.util.Scanner;
import java.util.InputMismatchException;
//import java.io.IOException;
public class MAINEXCEPCIONES {

    public static void main(String[] args) {
        //try = intentar catch= atrapar //finally 
        Scanner sc=new Scanner(System.in);
        
        try {
            int a=sc.nextInt();
            int b=sc.nextInt();
            int c=a/b;
            System.out.println(c+" ");
        }catch (InputMismatchException ei)
        {
            System.out.println("Nose puede ingresar letras!! "+ei.getMessage());
        }
        catch(ArithmeticException e)
        {
            System.out.println("No se puede Dividir entre 0"+e.getMessage());
        }
        
    }
    
}
