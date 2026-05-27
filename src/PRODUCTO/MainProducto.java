
package PRODUCTO;

import java.time.LocalDate;

public class MainProducto {
    public static void main(String[] args) throws ProdVencido {
        PRODUCTO p1=new PRODUCTO(LocalDate.of(2026,5,28));
        try {
            p1.vender();
        } catch (ProdVencido e) {
            System.out.println(e.getMessage());
        }
        
        
    }
}
