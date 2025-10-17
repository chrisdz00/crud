import java.util.Scanner;
import model.Usuario;
import repository.UsuarioRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuarioRepository usuarioRepository = new UsuarioRepository();

        // INSERTAR USUARIO
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese edad: ");
        Long edad = scanner.nextLong();
        scanner.nextLine(); 

        Usuario usuario = new Usuario(nombre, edad);
        usuarioRepository.insertarUsuario(usuario);

        // LISTAR USUARIOS
        System.out.println("\nLista de usuarios:");
        for (Usuario u : usuarioRepository.listaruUsuarios()) {
            System.out.println("ID: " + u.getId() + 
                               " Nombre: " + u.getNombre() + 
                               " Edad: " + u.getEdad());
        }
        
        
        System.out.print("\nIngrese ID del usuario que desea actualizar: ");
        long idActualizar = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Nuevo nombre: ");
        String nuevoNombre = scanner.nextLine();

        System.out.print("Nueva edad: ");
        long nuevaEdad = scanner.nextLong();
        scanner.nextLine();

        usuarioRepository.actualizarUsuario(idActualizar, nuevoNombre, nuevaEdad);

        
        System.out.print("\nIngrese ID del usuario que desea eliminar: ");
        long idEliminar = scanner.nextLong();

        usuarioRepository.eliminarUsuario(idEliminar);

        
        System.out.println("\nLista final de usuarios:");
        for (Usuario u : usuarioRepository.listaruUsuarios()) {
            System.out.println("ID: " + u.getId() + 
                               " Nombre: " + u.getNombre() + 
                               " Edad: " + u.getEdad());
        }

        scanner.close();
    }
}
