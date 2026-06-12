package Libreria;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class App {
 public static void reinicioVariables(){

    
 }
    public static void soloNum() {
        System.out.println("!!!!Solo numeros en este apartado!!!!");
        System.out.println("***************************************************************************");
    }

    public static void main(String[] args) {
        ArrayList<LibroFisico> libro = new ArrayList<LibroFisico>();
         ArrayList<LibroDigital> libroD = new ArrayList<LibroDigital>();
        ArrayList<Autor> autor = new ArrayList<Autor>();
        ArrayList<Editorial> editorial = new ArrayList<Editorial>();

        // Datos de prueba iniciales
        libro.add(new LibroFisico("Querido John", "Nicolas Sparks", "RG Editorial", 499.99f, "07/08/2012", 3));
        libro.add(new LibroFisico("The last crypt", "Fernando Gamboa", "FG Editorial", 699.99f, "07/01/2010", 20));
         libroD.add(new LibroDigital("La calabera de cristal", "Michael jakcson", "p Causas", 699.99f, "05/01/2024"));
        String readTitulo, readAutor, readEditorial, readFPub;
        String readNAutor, readWeb, readEmail, readTipo="";
        String readNEditorial, readDirec, readcon, readtel, readperC,readgenero="";
        double readPre;
        int numLib, datoMod=0 , readCant;
        boolean condicion = false, condicion2 = false;
        String comfirm = "S";
        int opc = 0, libOpc = 0;
        
        Scanner ob = new Scanner(System.in);
        Scanner entrada = new Scanner(System.in);

        System.out.println("\n---------Bienvenidos al sistema de administracion de la libreria-----------");

        while (opc != 4) {
            while (condicion == false) {
                try {
                    System.out.println("\n---------------------------Menu principal----------------------------------\n");
                    System.out.println("Ingresa el numero de la opcion a realizar");
                    System.out.println("1. Libros\n2. Autores\n3. Editoriales\n4. Salir");
                    
                    opc = ob.nextInt();
                    condicion = true;
                } catch (InputMismatchException e) {
                    soloNum();
                    ob.nextLine();
                }
            }
            condicion = false;

           switch (opc) {
    case 1: //Libros------------------------------------------------------------------------------------
        libOpc = 0;
        while (libOpc != 6) {
            while (condicion == false) {
                try {
                    System.out.println("\n--------------------------------Libros-------------------------------------\n");
                    System.out.println("1. Agregar\n2. Editar\n3. Consultar\n4. Eliminar\n5. Vender\n6. Regresar");
                    libOpc = ob.nextInt();
                    condicion = true;
                } catch (InputMismatchException e) { 
                    soloNum(); ob.nextLine(); 
                }
            }
            condicion = false;

            switch (libOpc) {
                case 1: //Agregar libros----------------------------------------
                    while (condicion == false) {
                        try {
                            System.out.println("Que tipo de libro deseas agregar?\n1. Fisico\n2. Digital");
                            datoMod = ob.nextInt();
                            condicion = true;
                        } catch (InputMismatchException e) {
                            soloNum(); ob.nextLine();
                        }
                    }
                    condicion = false;

                    switch (datoMod) {
                        case 1:
                            while (condicion2 == false) {
                                try {
                                    System.out.print("Titulo: "); 
                                    readTitulo = entrada.nextLine();
                                    System.out.print("Autor: "); 
                                    readAutor = entrada.nextLine();
                                    System.out.print("Editorial: "); 
                                    readEditorial = entrada.nextLine();
                                    System.out.print("Precio: "); 
                                    readPre = entrada.nextDouble();
                                    entrada.nextLine();
                                    System.out.println("El formato para el siguiente apartado es (dd/mm/yyyy)");
                                    System.out.print("Fecha Publicacion: "); 
                                    readFPub = entrada.nextLine();
                                    System.out.println("Cantidad: ");
                                    readCant = entrada.nextInt();
                                    libro.add(new LibroFisico(readTitulo, readAutor, readEditorial, (float)readPre, readFPub, readCant));
                                    condicion2 = true;
                                } catch (Exception e) { soloNum(); entrada.nextLine(); }
                            }
                            condicion2 = false;
                            break;
                        case 2: 
                            while (condicion2 == false) {
                                try {
                                    System.out.print("Titulo: "); 
                                    readTitulo = entrada.nextLine();
                                    System.out.print("Autor: "); 
                                    readAutor = entrada.nextLine();
                                    System.out.print("Editorial: "); 
                                    readEditorial = entrada.nextLine();
                                    System.out.print("Precio: "); 
                                    readPre = entrada.nextDouble();
                                    entrada.nextLine();
                                    System.out.println("El formato para el siguiente apartado es (dd/mm/yyyy)");
                                    System.out.print("Fecha Publicacion: "); 
                                    readFPub = entrada.nextLine();
                                    libroD.add(new LibroDigital(readTitulo, readAutor, readEditorial, (float)readPre, readFPub));
                                    condicion2 = true;
                                } catch (Exception e) { soloNum(); entrada.nextLine(); }
                            }
                            condicion2 = false;
                            break;
                        default:
                            break;
                    }
                    break;

                case 2: //Editar Libros--------------------------------------------------------------------
                    while (condicion == false) {
                        try {
                            System.out.println("Que tipo de libro deseas editar?\n1. Fisico\n2. Digital");
                            datoMod = ob.nextInt();
                            condicion = true;
                        } catch (InputMismatchException e) {
                            soloNum(); ob.nextLine();
                        }
                    }
                    condicion = false;

                    switch (datoMod) {
                        case 1:
                            while (condicion2 == false) {
                                try {
                                    if(libro.isEmpty()) { 
                                        System.out.println("No hay registros."); 
                                        break; 
                                    }
                                    for (int i = 0; i < libro.size(); i++) {
                                        System.out.println("---------------------------------");
                                        System.out.println((i + 1) + ". " + libro.get(i).datosLibro());
                                    }
                                    System.out.println("---------------------------------");
                                    System.out.print("Numero de libro a editar: ");
                                    numLib = entrada.nextInt();
                                    libro.get(numLib - 1).infoLibro();
                                    System.out.println("---------------------------------");
                                    System.out.print("¿Que dato quieres modificar?: ");
                                    datoMod = entrada.nextInt(); entrada.nextLine();
                                    switch (datoMod) {
                                        case 1: System.out.print("Nuevo Titulo: "); 
                                            libro.get(numLib-1).setTitulo(entrada.nextLine()); 
                                            break;
                                        case 2: System.out.print("Nuevo Autor: "); 
                                            libro.get(numLib-1).setAutor(entrada.nextLine()); 
                                            break;
                                        case 3: System.out.print("Nueva Editorial: "); 
                                            libro.get(numLib-1).setEditorial(entrada.nextLine()); 
                                            break;
                                        case 4: 
                                            System.out.println("El formato para el siguiente apartado es (dd/mm/yyyy)");
                                            System.out.print("Nueva Fecha: "); 
                                            libro.get(numLib-1).setFPub(entrada.nextLine());
                                            break;
                                        case 5:
                                            System.out.print("Nuevo Precio: "); 
                                            libro.get(numLib-1).setPrecio(entrada.nextFloat()); 
                                            break;
                                        case 6:
                                            System.out.println("Nueva cantidad: ");
                                            libro.get(numLib-1).setCopias(entrada.nextInt());
                                            break;
                                    }
                                    condicion2 = true;
                                } catch (Exception e) { soloNum(); entrada.nextLine(); }
                            }
                            condicion2 = false;
                            break;

                        case 2:
                            while (condicion2 == false) {
                                try {
                                    if(libroD.isEmpty()) { 
                                        System.out.println("No hay registros."); 
                                        break; 
                                    }
                                    for (int i = 0; i < libroD.size(); i++) {
                                        System.out.println("---------------------------------");
                                        System.out.println((i + 1) + ". " + libroD.get(i).datosLibro());
                                    }
                                    System.out.println("---------------------------------");
                                    System.out.print("Numero de libro a editar: ");
                                    numLib = entrada.nextInt();
                                    libroD.get(numLib - 1).infoLibro();
                                    System.out.println("---------------------------------");
                                    System.out.print("¿Que dato quieres modificar?: ");
                                    datoMod = entrada.nextInt(); entrada.nextLine();
                                    switch (datoMod) {
                                        case 1: System.out.print("Nuevo Titulo: "); 
                                            libroD.get(numLib-1).setTitulo(entrada.nextLine()); 
                                            break;
                                        case 2: System.out.print("Nuevo Autor: "); 
                                            libroD.get(numLib-1).setAutor(entrada.nextLine()); 
                                            break;
                                        case 3: System.out.print("Nueva Editorial: "); 
                                            libroD.get(numLib-1).setEditorial(entrada.nextLine()); 
                                            break;
                                        case 4: 
                                            System.out.println("El formato para el siguiente apartado es (dd/mm/yyyy)");
                                            System.out.print("Nueva Fecha: "); 
                                            libroD.get(numLib-1).setFPub(entrada.nextLine());
                                            break;
                                        case 5:
                                            System.out.print("Nuevo Precio: "); 
                                            libroD.get(numLib-1).setPrecio(entrada.nextFloat()); 
                                            break;
                                    }
                                    condicion2 = true;
                                } catch (Exception e) { soloNum(); entrada.nextLine(); }
                            }
                            condicion2 = false;
                            break;
                        default:
                            break;
                    }
                    break;

                case 3://Consultar Libros--------------------------------------------------
                    while (condicion == false) {
                        try {
                            System.out.println("Que tipo de libro deseas consultar?\n1. Fisico\n2. Digital\n3. Todos");
                            datoMod = ob.nextInt();
                            condicion = true;
                        } catch (InputMismatchException e) {
                            soloNum(); ob.nextLine();
                        }
                    }
                    condicion = false;

                    switch (datoMod) {
                        case 1:
                            System.out.println("-------------------------Libros Fisicos------------------------\n");
                            System.out.println("---------------------------------");
                            for (LibroFisico l : libro) System.out.println(l.datosLibro() + "\n---------------------------------");
                            break;
                        case 2:
                            System.out.println("------------------------Libros Digitales-----------------------\n");
                            System.out.println("---------------------------------");
                            for (LibroDigital l : libroD) System.out.println(l.datosLibro() + "\n---------------------------------");
                            break;
                        case 3:
                            System.out.println("-------------------------Libros Fisicos------------------------\n");
                            System.out.println("---------------------------------");
                            for (LibroFisico l : libro) System.out.println(l.datosLibro() + "\n---------------------------------");
                            System.out.println("\n");
                            System.out.println("------------------------Libros Digitales-----------------------\n");
                            System.out.println("---------------------------------");
                            for (LibroDigital l : libroD) System.out.println(l.datosLibro() + "\n---------------------------------");
                            break;
                    }
                    break;

                case 4://Eliminar Libros-----------------------------------------
                    comfirm = "S";
                    while (condicion == false) {
                        try {
                            System.out.println("Que tipo de libro deseas dar de baja?\n1. Fisico\n2. Digital");
                            datoMod = ob.nextInt();
                            condicion = true;
                        } catch (InputMismatchException e) {
                            soloNum(); ob.nextLine();
                        }
                    }
                    condicion = false;

                    switch (datoMod) {
                        case 1:
                            while (comfirm.equalsIgnoreCase("S") ) {
                                if(libro.isEmpty()){
                                    System.out.println("\nNo hay libros registrados");
                                    break;
                                }
                                try {
                                    System.out.println("---------------------------------");
                                    for (int i = 0; i < libro.size(); i++) {
                                        System.out.println((i + 1) + ". " + libro.get(i).datosLibro());
                                        System.out.println("---------------------------------");
                                    }
                                    System.out.print("Numero a eliminar: "); numLib = entrada.nextInt(); entrada.nextLine();
                                    System.out.print("¿Seguro? S/N: ");
                                    if (entrada.nextLine().equalsIgnoreCase("S")) libro.remove(numLib - 1);
                                    System.out.print("¿Borrar otro? S/N: "); comfirm = entrada.nextLine();
                                } catch (Exception e) {
                                    soloNum(); entrada.nextLine(); 
                                }
                            }
                            break;
                        case 2:
                            while (comfirm.equalsIgnoreCase("S")) {
                                if(libroD.isEmpty()){
                                    System.out.println("\nNo hay libros registrados");
                                    break;
                                }
                                try {
                                    System.out.println("---------------------------------");
                                    for (int i = 0; i < libroD.size(); i++) {
                                        System.out.println((i + 1) + ". " + libroD.get(i).datosLibro());
                                        System.out.println("---------------------------------");
                                    }
                                    System.out.print("Numero a eliminar: "); numLib = entrada.nextInt(); entrada.nextLine();
                                    System.out.print("¿Seguro? S/N: ");
                                    if (entrada.nextLine().equalsIgnoreCase("S")) libroD.remove(numLib - 1);
                                    System.out.print("¿Borrar otro? S/N: "); comfirm = entrada.nextLine();
                                } catch (Exception e) {
                                    soloNum(); entrada.nextLine(); 
                                }
                            }
                            break;
                        default:
                            break;
                    }
                    break;

                case 5://Venta de Libros-----------------------------------------------------
                    libOpc = 0;
                    while (condicion == false) {
                        try {
                            System.out.println("Que tipo de libro se esta vendiendo? \n1. Fisico\n2. Digital");
                            libOpc = ob.nextInt();
                            condicion = true;
                        } catch (InputMismatchException e) {
                            soloNum(); ob.nextLine();
                        }
                    }
                    condicion = false;

                    switch (libOpc) {
                        case 1:
                           
                            while (condicion2 == false) {
                                try {
                                    if(libro.isEmpty()) {
                                        System.out.println("No hay registros.");
                                        break;
                                    }
                                    for (int i = 0; i < libro.size(); i++) {
                                        System.out.println("---------------------------------");
                                        System.out.println((i + 1) + ". " + libro.get(i).datosLibro());
                                    }
                                    System.out.println("---------------------------------");
                                    System.out.print("Numero de libro a vender: ");
                                    numLib = entrada.nextInt();
                                    
                            
                                    if (libro.get(numLib - 1).getCopias() > 0) {
                                        int actuales = libro.get(numLib - 1).getCopias();
                                        libro.get(numLib - 1).setCopias(actuales - 1);
                                        System.out.println("¡Venta procesada con éxito!");
                                        libro.get(numLib - 1).infoLibro();
                                    } else {
                                        System.out.println("No se puede vender. ¡Stock agotado!");
                                    }
                                    condicion2 = true;
                                } catch (Exception e) { soloNum(); entrada.nextLine(); }
                            }
                            condicion2 = false;
                            break;
                            
                        case 2:
                            while (condicion2 == false) {
                                try {
                                    for (int i = 0; i < libroD.size(); i++) {
                                        System.out.println("---------------------------------");
                                        System.out.println((i + 1) + ". " + libroD.get(i).datosLibro());
                                    }
                                    System.out.println("---------------------------------");
                                    System.out.print("Numero de libro a vender: ");
                                    numLib = entrada.nextInt();
                                    System.out.println("---------------------------------\n");
                                    libroD.get(numLib - 1).generaLink();
                                     System.out.println("\n---------------------------------");
                                    condicion2 = true;
                                } catch (Exception e) { soloNum(); entrada.nextLine(); }
                            }
                            condicion2 = false;
                            break;
                        default:
                            break;
                    }
                    break;
            }
        }
        break;

                 
//Autores---------------------------------------------------------------------------------------------------------------------------
                case 2: 
                  libOpc = 0;
while (libOpc != 5) {
    while (condicion == false) {
        try {
            System.out.println("\n------------------------------Autores--------------------------------------");
            System.out.println("1. Agregar\n2. Editar\n3. Consultar\n4. Eliminar\n5. Regresar");
            libOpc = ob.nextInt();
            condicion = true;
        } catch (InputMismatchException e) { soloNum(); ob.nextLine(); }
    }
    condicion = false;

    switch (libOpc) {
        case 1:
            condicion2 = false; 
            while (condicion2 == false) {
                try {
                    System.out.print("Nombre Autor: "); 
                    readNAutor = entrada.nextLine();
                    
                    System.out.print("Web: "); 
                    readWeb = entrada.nextLine();
                    
                    System.out.print("Email: "); 
                    readEmail = entrada.nextLine();

                    System.out.println("\nSeleccione el tipo de Autor:");
                    System.out.println("1. Ficción");
                    System.out.println("2. Fantasía");
                    System.out.println("3. Terror");
                    System.out.println("4. Romántico");
                    System.out.println("5. Historia");
                    System.out.print("Opción: ");
                    int tipoOpc = entrada.nextInt();
                    entrada.nextLine();

                    Autor nuevoAutor = null;

                    switch (tipoOpc) {
                        case 1:
                            nuevoAutor = new Autor(readNAutor, readWeb, readEmail, "Ficción");
                            break;
                        case 2: 
                            nuevoAutor = new Autor(readNAutor, readWeb, readEmail, "Fantasía");
                            break;
                        case 3:
                            nuevoAutor = new Autor(readNAutor, readWeb, readEmail, "Terror");
                            break;
                        case 4:
                            nuevoAutor = new Autor(readNAutor, readWeb, readEmail, "Romántico");
                            break;
                        case 5:
                            nuevoAutor = new Autor(readNAutor, readWeb, readEmail, "Historia");
                            break;
                        default: {
                            System.out.println("Tipo no válido → Guardando como General");
                            nuevoAutor = new Autor(readNAutor, readWeb, readEmail, "General");
                        }
                    }

                    autor.add(nuevoAutor);
                    System.out.println("¡Autor agregado exitosamente!");
                    condicion2 = true; 
                } catch (Exception e) {
                    soloNum();
                    entrada.nextLine();
                }
            }
            condicion2 = false;
            break;

        case 2: 
            condicion2 = false; 
            while (condicion2 == false) {
                try {
                    if(autor.isEmpty()) { 
                        System.out.println("Lista vacia."); 
                        break; 
                    }
                    for (int i = 0; i < autor.size(); i++) {
                        System.out.println((i + 1) + ". " + autor.get(i).datosAutor());
                    }
                    System.out.print("Numero de autor a editar: ");
                    numLib = entrada.nextInt();
                    autor.get(numLib - 1).informacionAutor();
                    System.out.print("¿Que dato quieres modificar?: ");
                    datoMod = entrada.nextInt(); entrada.nextLine();
                    
                    switch (datoMod) {
                        case 1: 
                            System.out.print("Nuevo Nombre: "); 
                            autor.get(numLib-1).setAutor(entrada.nextLine()); 
                            break;
                        case 2: 
                            System.out.print("Nueva Web: "); 
                            autor.get(numLib-1).setWeb(entrada.nextLine()); 
                            break;
                        case 3: 
                            System.out.print("Nuevo Email: "); 
                            autor.get(numLib-1).setEmail(entrada.nextLine()); 
                            break;
                        case 4: 
                            boolean condicionTipo = false; 
                            while (condicionTipo == false) {
                                try {
                                    System.out.println("\nSeleccione el tipo de Autor:");
                                    System.out.println("1. Ficción");
                                    System.out.println("2. Fantasía");
                                    System.out.println("3. Terror");
                                    System.out.println("4. Romántico");
                                    System.out.println("5. Historia");
                                    System.out.print("Opción: ");
                                    int tipoOpc = entrada.nextInt();
                                    entrada.nextLine();

                                    switch (tipoOpc) {
                                        case 1: 
                                        autor.get(numLib-1).setTipoAutor("Ficción"); 
                                        break;
                                        case 2: 
                                        autor.get(numLib-1).setTipoAutor("Fantasía"); 
                                        break;
                                        case 3:
                                             autor.get(numLib-1).setTipoAutor("Terror"); 
                                        break;
                                        case 4:
                                             autor.get(numLib-1).setTipoAutor("Romantico"); 
                                        break;
                                        case 5:
                                             autor.get(numLib-1).setTipoAutor("Historia"); 
                                        break;
                                        default:
                                            System.out.println("Tipo no válido → Guardando como General");
                                            autor.get(numLib-1).setTipoAutor("General");
                                    }
                                    System.out.println("Autor modificado correctamente");
                                    condicionTipo = true;
                                } catch (Exception e) {
                                    soloNum();
                                    entrada.nextLine();
                                }
                            }
                            break;
                    }
                    condicion2 = true; 
                } catch (Exception e) { 
                    soloNum(); entrada.nextLine(); 
                }
            }
            condicion2 = false; 
            break;

        case 3:
            if(autor.isEmpty()) {
                System.out.println("\nNo hay autores registrados.");
            } else {
                for (Autor a : autor) System.out.println(a.datosAutor() + "\n*******************");
            }
            break;

        case 4:
            comfirm = "S"; 
            while (comfirm.equalsIgnoreCase("S")) {
                if (autor.isEmpty()) {
                    System.out.println("\nNo hay autores registrados");
                    break;
                }
                try {
                    System.out.println("---------------------------------");
                    for (int i = 0; i < autor.size(); i++) {
                        System.out.println((i + 1) + ". " + autor.get(i).datosAutor());
                        System.out.println("---------------------------------");
                    }
                    System.out.print("Numero de autor a eliminar: "); 
                    int numAut = entrada.nextInt(); 
                    entrada.nextLine(); 
                    
                    System.out.print("¿Seguro que deseas eliminar este autor? S/N: ");
                    if (entrada.nextLine().equalsIgnoreCase("S")) {
                        autor.remove(numAut - 1);
                        System.out.println("¡Autor eliminado con éxito!");
                    }
                    
                    System.out.print("¿Borrar otro autor? S/N: "); 
                    comfirm = entrada.nextLine();
                    
                } catch (Exception e) {
                    soloNum(); 
                    entrada.nextLine(); 
                }
            }
            break;
    }
}
                    break;

              case 3: 
    libOpc = 0;
    while (libOpc != 5) {
        while (condicion == false) {
            try {
                System.out.println("\n----------------------------Editoriales------------------------------------");
                System.out.println("1. Agregar\n2. Editar\n3. Consultar\n4. Eliminar\n5. Regresar");
                libOpc = ob.nextInt();
                condicion = true;
            } catch (InputMismatchException e) { soloNum(); ob.nextLine(); }
        }
        condicion = false;

        switch (libOpc) {
            case 1: 
                condicion2 = false; 
                while (condicion2 == false) {
                    try {
                        System.out.print("Nombre Editorial: "); readNEditorial = entrada.nextLine();
                        System.out.print("Dirección: "); readDirec = entrada.nextLine();
                        System.out.print("Contacto: "); readcon = entrada.nextLine();
                        System.out.print("Teléfono: "); readtel = entrada.nextLine();
                        System.out.print("Persona a Cargo: "); readperC = entrada.nextLine();

                        System.out.println("\nSeleccione el género principal de la Editorial:");
                        System.out.println("1. Ficción");
                        System.out.println("2. Fantasía");
                        System.out.println("3. Terror");
                        System.out.println("4. Romántico");
                        System.out.println("5. Historia");
                        System.out.print("Opción: ");
                        int tipoOpc = entrada.nextInt();
                        entrada.nextLine();

                        Editorial nuevaEditorial = null;

                        switch (tipoOpc) {
                            case 1: nuevaEditorial = new Editorial(readNEditorial, readDirec, readcon, readtel, readperC, "Ficción"); break;
                            case 2: nuevaEditorial = new Editorial(readNEditorial, readDirec, readcon, readtel, readperC, "Fantasía"); break;
                            case 3: nuevaEditorial = new Editorial(readNEditorial, readDirec, readcon, readtel, readperC, "Terror"); break;
                            case 4: nuevaEditorial = new Editorial(readNEditorial, readDirec, readcon, readtel, readperC, "Romántico"); break;
                            case 5: nuevaEditorial = new Editorial(readNEditorial, readDirec, readcon, readtel, readperC, "Historia"); break;
                            default:
                                System.out.println("Género no válido → Guardando como General");
                                nuevaEditorial = new Editorial(readNEditorial, readDirec, readcon, readtel, readperC, "General");
                                break;
                        }

                        editorial.add(nuevaEditorial);
                        System.out.println("¡Editorial agregada exitosamente!");
                        condicion2 = true;
                    } catch (Exception e) {
                        soloNum();
                        entrada.nextLine();
                    }
                }
                condicion2 = false;
                break;

            case 2: // Editar Editorial
                condicion2 = false;
                while (condicion2 == false) {
                    try {
                        if (editorial.isEmpty()) {
                            System.out.println("No hay editoriales registradas.");
                            break;
                        }

                        for (int i = 0; i < editorial.size(); i++) {
                            System.out.println((i + 1) + ". " + editorial.get(i).datosEditorial());
                        }

                        System.out.print("Número de editorial a editar: ");
                        numLib = entrada.nextInt();
                        entrada.nextLine();

                        Editorial ediEdit = editorial.get(numLib - 1);
                        ediEdit.infoEditorial();

                        System.out.print("¿Qué dato quieres modificar? (1-6): ");
                        datoMod = entrada.nextInt();
                        entrada.nextLine();

                        switch (datoMod) {
                            case 1:
                                System.out.print("Nuevo Nombre: ");
                                ediEdit.setNombre(entrada.nextLine());
                                break;
                            case 2:
                                System.out.print("Nueva Dirección: ");
                                ediEdit.setDireccion(entrada.nextLine());
                                break;
                            case 3:
                                System.out.print("Nuevo Contacto: ");
                                ediEdit.setContacto(entrada.nextLine());
                                break;
                            case 4:
                                System.out.print("Nuevo Teléfono: ");
                                ediEdit.setTelefono(entrada.nextLine());
                                break;
                            case 5:
                                System.out.print("Nueva Persona a Cargo: ");
                                ediEdit.setPerContacto(entrada.nextLine());
                                break;
                            case 6:
                                boolean condicionTipo = false; 
                                while (condicionTipo == false) {
                                    try {
                                        System.out.println("\nSeleccione el género principal de la Editorial:");
                                        System.out.println("1. Ficción");
                                        System.out.println("2. Fantasía");
                                        System.out.println("3. Terror");
                                        System.out.println("4. Romántico");
                                        System.out.println("5. Historia");
                                        System.out.print("Opción: ");
                                        int tipoOpc = entrada.nextInt();
                                        entrada.nextLine(); 

                                        switch (tipoOpc) {
                                            case 1: ediEdit.setGeneroPrincipal("Ficción"); break;
                                            case 2: ediEdit.setGeneroPrincipal("Fantasía"); break;
                                            case 3: ediEdit.setGeneroPrincipal("Terror"); break;
                                            case 4: ediEdit.setGeneroPrincipal("Romántico"); break;
                                            case 5: ediEdit.setGeneroPrincipal("Historia"); break;
                                            default:
                                                System.out.println("Tipo no válido → Guardando como General");
                                                ediEdit.setGeneroPrincipal("General");
                                                break;
                                        }
                                        condicionTipo = true; 
                                    } catch (Exception e) {
                                        soloNum();
                                        entrada.nextLine();
                                    }
                                }
                                break;
                            default:
                                System.out.println("Opción inválida");
                                break;
                        }
                        System.out.println("¡Editorial actualizada correctamente!");
                        condicion2 = true;

                    } catch (InputMismatchException e) {
                        soloNum();
                        entrada.nextLine();
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                        entrada.nextLine();
                    }
                }
                condicion2 = false;
                break;

            case 3: // Consultar Editoriales
                if (editorial.isEmpty()) {
                    System.out.println("No hay editoriales registradas.");
                    break;
                }

                System.out.println("\n------------------------- Lista de Editoriales ------------------------");
                for (Editorial ed : editorial) {
                    System.out.println("---------------------------------");
                    System.out.println(ed.datosEditorial());
                    System.out.println("---------------------------------");
                }
                break;

            case 4: // Eliminar Editoriales
                comfirm = "S";
                while (comfirm.equalsIgnoreCase("S")) {
                    try {
                        if (editorial.isEmpty()) {
                            System.out.println("\nNo hay editoriales registradas.");
                            break;
                        }

                        System.out.println("---------------------------------");
                        for (int i = 0; i < editorial.size(); i++) {
                            System.out.println((i + 1) + ". " + editorial.get(i).datosEditorial());
                            System.out.println("---------------------------------");
                        }

                        System.out.print("Número de editorial a eliminar: ");
                        numLib = entrada.nextInt();
                        entrada.nextLine();

                        System.out.print("¿Seguro que deseas eliminarla? (S/N): ");
                        if (entrada.nextLine().equalsIgnoreCase("S")) {
                            editorial.remove(numLib - 1);
                            System.out.println("Editorial eliminada correctamente.");
                        } else {
                            System.out.println("Eliminación cancelada.");
                        }

                        System.out.print("¿Eliminar otra? (S/N): ");
                        comfirm = entrada.nextLine();
                    } catch (Exception e) {
                        soloNum();
                        entrada.nextLine();
                    }
                }
                break;
        }
    }
    break;
            }
                 }
        
        ob.close();
        entrada.close();
    }
}