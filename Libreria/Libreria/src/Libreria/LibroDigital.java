package Libreria;

public class LibroDigital extends libros implements iDigital{
public LibroDigital(String tit, String aut, String edi, double pre, String fec){
   this.titulo=tit;
this.autor=aut;
this.editorial=edi;
this.precio=pre;
this.fecha=fec;

}

public void infoLibro(){
  System.out.println("1. Titulo "+ this.titulo);
  System.out.println("2. Autor: "+this.autor);
  System.out.println("3. Editorial: "+this.editorial);
  System.out.println("4. Fecha de publicacion: "+this.fecha);
  System.out.println("5. Precio: "+this.precio);
  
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
    +"\nPrecio: "+this.precio+"\nFecha de publicacion: "+this.fecha;
}

@Override
public void generaLink() {

    String urlTitulo = this.titulo.toLowerCase().trim().replaceAll("[^a-z0-9]", "-");
    int token = (int)(Math.random() * 900000 + 100000); 
    String linkFalso = "https://bibliotecadigital.com/download/" + urlTitulo + "?token=" + token;
    
    System.out.println("Enlace de descarga generado con exito:");
    System.out.println(linkFalso);
}

@Override
public void tamanioArchivo() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'tamanioArchivo'");
}

@Override
public void formatoArchivo() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'formatoArchivo'");
}


}
