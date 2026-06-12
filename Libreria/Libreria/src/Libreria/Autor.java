package Libreria;

// ==================== INTERFACES PARA TIPOS DE AUTOR ====================

interface AutorFiccionInterface {
    void mostrarCaracteristicasFiccion();
}

interface AutorFantasiaInterface {
    void mostrarCaracteristicasFantasia();
}

interface AutorTerrorInterface {
    void mostrarCaracteristicasTerror();
}

interface AutorRomanticoInterface {
    void mostrarCaracteristicasRomantico();
}

interface AutorHistoriaInterface {
    void mostrarCaracteristicasHistoria();
}

// ==================== CLASE BASE ====================

public class Autor {

    private String nombre;
    private String pagina;   // Web
    private String email;
    private String tipoAutor; // Para saber el tipo (Ficción, Fantasía, etc.)

    // Constructor vacío
    protected Autor() {
        System.out.println("Autor vacío creado");
    }

    // Constructor principal
    public Autor(String nom, String web, String mail, String tipo) {
        this.nombre = nom;
        this.pagina = web;
        this.email = mail;
        this.tipoAutor = tipo != null ? tipo : "General";
    }

    public void informacionAutor() {
        System.out.println("1. Nombre: " + this.nombre);
        System.out.println("2. Web: " + this.pagina);
        System.out.println("3. Email: " + this.email);
        System.out.println("4. Tipo: " + this.tipoAutor);
    }

    public String datosAutor() {
        return "Nombre: " + nombre +
               "\nWeb: " + pagina +
               "\nEmail: " + email +
               "\nTipo: " + tipoAutor + "\n";
    }

    // Getters
    public String getAutor() { return nombre; }
    public String getWeb() { return pagina; }
    public String getEmail() { return email; }
    public String getTipoAutor() { return tipoAutor; }

    // Setters públicos
    public void setAutor(String nom) { this.nombre = nom; }
    public void setWeb(String web) { this.pagina = web; }
    public void setEmail(String mail) { this.email = mail; }
    public void setTipoAutor(String tipo) { this.tipoAutor = tipo; }
}

// ==================== CLASES ABSTRACTAS POR TIPO DE AUTOR ====================

abstract class AutorFiccion extends Autor implements AutorFiccionInterface {
    public AutorFiccion(String nom, String web, String mail) {
        super(nom, web, mail, "Ficción");
    }
    @Override
    public void mostrarCaracteristicasFiccion() {
        System.out.println("→ Autor de Ficción: escribe historias imaginarias o realistas.");
    }
}

abstract class AutorFantasia extends Autor implements AutorFantasiaInterface {
    public AutorFantasia(String nom, String web, String mail) {
        super(nom, web, mail, "Fantasía");
    }
    @Override
    public void mostrarCaracteristicasFantasia() {
        System.out.println("→ Autor de Fantasía: crea mundos mágicos y épicos.");
    }
}

abstract class AutorTerror extends Autor implements AutorTerrorInterface {
    public AutorTerror(String nom, String web, String mail) {
        super(nom, web, mail, "Terror");
    }
    @Override
    public void mostrarCaracteristicasTerror() {
        System.out.println("→ Autor de Terror: especialista en miedo y suspenso.");
    }
}

abstract class AutorRomantico extends Autor implements AutorRomanticoInterface {
    public AutorRomantico(String nom, String web, String mail) {
        super(nom, web, mail, "Romántico");
    }
    @Override
    public void mostrarCaracteristicasRomantico() {
        System.out.println("→ Autor Romántico: enfocado en relaciones y emociones.");
    }
}

abstract class AutorHistoria extends Autor implements AutorHistoriaInterface {
    public AutorHistoria(String nom, String web, String mail) {
        super(nom, web, mail, "Historia");
    }
    @Override
    public void mostrarCaracteristicasHistoria() {
        System.out.println("→ Autor de Historia: escribe sobre hechos históricos o épocas reales.");
    }
}
