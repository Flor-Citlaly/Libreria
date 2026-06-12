package Libreria;
public abstract class libros {
public String titulo, autor, editorial, fecha;
public double precio;

public void venderLibro(){
    System.out.println(this.titulo+"vendido con exito");
}

}
