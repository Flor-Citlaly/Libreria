package Libreria;

public class Editorial {
String nombre, direccion, contacto, telefono, perContacto;
    protected void agregarEditorial(){
        System.out.println("Agregando Editorial..");
    }
    protected void editarEditorial(){
        System.out.println("Editando Editorial");
    }
    protected void eliminarEditorial(){
   System.out.println("Eliminando editorial...");
     
    }
    protected void consultarEditorial(){
        System.out.println("ConsultandoEditorial....");
    }
    protected void infoEditorial(){
         System.out.println("1. Editorial: "+ this.nombre);
  System.out.println("2. Direccion: "+this.direccion);
  System.out.println("3. Contacto: "+this.contacto);
  System.out.println("4. Telefono: "+this.telefono);
  System.out.println("5. Contacto De la persona: "+this.perContacto);
    }
    public Editorial(String nom, String dir, String con, String tel, String contP){
   this.nombre=nom;
   this.direccion=dir;
   this.contacto=con;
   this.telefono=tel;
this.perContacto=contP;
}
protected void setNEditorial(String nom){
    this.nombre=nom;
}
protected void setDireccion(String dir){
    this.direccion=dir;
}
protected void setContacto(String con){
    this.contacto=con;
}
protected void setTelefono(String tel){
    this.telefono=tel;
}
protected void setPContacto(String contP){
    this.perContacto=contP;
}
protected String getNEditorial(){
    return this.nombre;
}
protected String getDireccion(){
    return this.direccion;
}
protected String getContacto(){
    return this.contacto;
}
protected String getTelefono(){
    return this.telefono;
}
protected String getPContacto(){
    return this.perContacto;
}
protected String datosEditorial(){
    return "Editorial: "+this.nombre+"\nDireccion: "+this.direccion+"\nContacto: "+this.contacto
    +"\nTelefono: "+this.telefono+"\nTelefono personal: "+this.perContacto+"\n";
}
}

