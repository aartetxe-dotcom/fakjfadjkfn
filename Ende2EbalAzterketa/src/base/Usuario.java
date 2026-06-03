package base;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;


public class Usuario {

    
    private int id;
    private String nombre;
    private String apellido;
    private String nombreUsuario;
    private String contrasena;
    private boolean activo;

    public Usuario() {}

    public Usuario(int id, String nombre, String apellido,
                   String nombreUsuario, String contrasena, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.activo = activo;
    }

    
    public int getId() { return id; }  
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

 
    @Override
    public String toString() {
        return id + " - " + nombre + " " + apellido +
               " (" + nombreUsuario + ") Activo: " + activo;
    }


    public static ArrayList<Usuario> cargarDatos(String nombreFichero) {
        ArrayList<Usuario> lista = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(nombreFichero))) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] z = linea.split(":");
                Usuario u = new Usuario(
                        Integer.parseInt(z[0]),
                        z[1],
                        z[2],
                        z[1],
                        z[3],
                        z[4].equals("1"));
                lista.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }


    public static void guardarDatos(ArrayList<Usuario> lista, String nombreFichero) {
        try (FileWriter fw = new FileWriter(nombreFichero)) {
            for (Usuario u : lista) {
                String linea =
                        u.getId() + ":" +
                        u.getNombre() + ":" +
                        u.getApellido() + ":" +
                        u.getContrasena() + ":" +
                        (u.isActivo() ? "1" : "0") + "\n";
                fw.write(linea);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}