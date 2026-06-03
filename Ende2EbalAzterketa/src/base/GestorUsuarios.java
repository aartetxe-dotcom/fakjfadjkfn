package base;

import java.util.ArrayList;
import java.util.Scanner;


public class GestorUsuarios {

       static Scanner sc = new Scanner(System.in);

       static String fichero = "usuarios.txt";

     	public static void main(String[] args) {

    		
    	 	System.out.println("Inicio de la aplicación");

        ArrayList<Usuario> lista = Usuario.cargarDatos(fichero);
        int opcion = -1;
        
         while (opcion != 0) {
            // Menú
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Mostrar usuarios");
            System.out.println("2. Eliminar usuario");
            System.out.println("3. Crear usuario");
            System.out.println("4. Modificar usuario");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
            case 1 -> mostrar(lista);
            case 2 -> eliminar(lista);
            case 3 -> crear(lista);
            case 4 -> modificar(lista);
            case 0 -> System.out.println("Saliendo del programa...");
            default -> System.out.println("Opción no válida");
            }

            Usuario.guardarDatos(lista, fichero);
        }
    }

       static void mostrar(ArrayList<Usuario> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay usuarios para mostrar.");
        } else {
            for (Usuario u : lista) {
                System.out.println(u.toString());
            }
        }
    }

     static void eliminar(ArrayList<Usuario> lista) {
    	   	System.out.print("Ingrese el Id del usuario a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean eliminado = false;

        for (Usuario u : lista) {
            if (u.getId() == id) {
                lista.remove(u);
                eliminado = true;
                System.out.println("Usuario eliminado correctamente: " + u.getNombreUsuario());
                break;
            }
        }

        if (!eliminado) {
            System.out.println("Usuario no encontrado.");
        }
    }

       static void crear(ArrayList<Usuario> lista) {
    	  	System.out.print("Ingrese el nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese el apellido: ");
        String apellido = sc.nextLine();
        System.out.print("Ingrese el nombre de usuario: ");
        String nombreUsuario = sc.nextLine();
        for (Usuario u : lista) {
            if (u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)) {
                System.out.println("ERROR: ¡ese usuario ya existe!");
                return;
            }
        }

        // Contraseña
        String pass;
        do {
            System.out.print("Ingrese la contraseña (mínimo 8 caracteres): ");
            pass = sc.nextLine();
        } while (pass.length() < 8);
        

        // Generar nuevo Id
        int nuevoId = lista.isEmpty() ? 1 : lista.get(lista.size() - 1).getId() + 1;

        Usuario u = new Usuario(nuevoId, nombre, apellido, nombreUsuario, pass, true);
        lista.add(u);
        System.out.println("Usuario creado correctamente: " + nombreUsuario);
    }

      static void modificar(ArrayList<Usuario> lista) {
    	   	System.out.print("Ingrese el Id del usuario a modificar: ");
        int id = sc.nextInt();
        sc.nextLine();	
        
        
        

        for (Usuario u : lista) {
            if (u.getId() == id) {
                System.out.print("Nombre actual (" + u.getNombre() + "): ");
                String nombre = sc.nextLine();
                u.setNombre(nombre);

                System.out.print("Apellido actual (" + u.getApellido() + "): ");
                String apellido = sc.nextLine();
                u.setApellido(apellido);

                System.out.println("Usuario modificado correctamente: " + u.getNombreUsuario());
                return;
            }
        }

        System.out.println("Usuario no encontrado.");
    }
}