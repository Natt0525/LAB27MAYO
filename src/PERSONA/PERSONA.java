package PERSONA;

public class PERSONA {
    //throws => cabecera de los metodos (este metodo podria dar una excepcion) 
    //throw =>lanzar la excepcion (raise )
    private String nombre;
    private int edad;

    public PERSONA() {
    }

    public PERSONA(String nombre, int edad) throws Exception{
        this.nombre = nombre;
        this.edad = edad;
        if(this.edad<0)
        {
            throw new Exception("No se puede edades negativas");
        }
    }
    public void mostrar()
    {
        System.out.println("nombre: "+nombre+" \nedad: "+edad);
    }
    
}
