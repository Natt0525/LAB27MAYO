/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PRODUCTO;
import java.time.LocalDate;
public class PRODUCTO {
    private LocalDate fechaVencimiento;

    public PRODUCTO() {
    }

    public PRODUCTO(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
    public void vender() throws ProdVencido
    {
       LocalDate hoy= LocalDate.now();
       if (fechaVencimiento.isBefore(hoy) || fechaVencimiento.equals(hoy))
       {
           throw new ProdVencido();
       }
       else
       {
           System.out.println("Producto vendido con exito");
       }
               
    }
}
