package Libreria;
public class LibroFisico extends libros implements iFisico{
public int copias;


public LibroFisico(String tit, String aut, String edi, double pre, String fec, int cop){
   this.titulo=tit;
this.autor=aut;
this.editorial=edi;
this.precio=pre;
this.fecha=fec;
this.copias=cop;
}

public void infoLibro(){
  System.out.println("1. Titulo "+ this.titulo);
  System.out.println("2. Autor: "+this.autor);
  System.out.println("3. Editorial: "+this.editorial);
  System.out.println("4. Fecha de publicacion: "+this.fecha);
  System.out.println("5. Precio: "+this.precio);
  System.out.println("6.Copias en el inventario:"+ this.copias);
}
//setters
protected void setTitulo(String tit){
this.titulo=tit;
}
protected void setAutor(String aut){
    this.autor=aut;
}
protected void setEditorial(String edi){
    this.editorial=edi;
}
protected void setPrecio(double price){
    this.precio=price;
}
protected void setFPub(String fpub){
    this.fecha=fpub;
}
//getters
public String getTitulo(){
    return this.titulo;
}
public String getAutor(){
    return this.autor;
}
public String getEditorial(){
    return this.editorial;
}
public double getPrecio(){
    return this.precio;
}
public String getFPub(){
    return this.fecha;
}

public String datosLibro(){
    return "Titulo: "+this.titulo+"\nAutor: "+this.autor+"\nEditorial: "+this.editorial
    +"\nPrecio: "+this.precio+"\nFecha de publicacion: "+this.fecha+"\nCantidad: "+this.copias;
}

@Override
public void prestar() {
    System.out.println(this.titulo + "Prestado Con Exito");
}

@Override
public void devolver() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'devolver'");
}

public int getCopias() {
    return this.copias;
}

public void setCopias(int copias) {
    this.copias = copias;
}


}
