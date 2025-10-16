import java.util.Scanner;
import model.Usuario;
import repository.UsuarioRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuarioRepository usuarioRepository = new UsuarioRepository();
        int opcion;

        do {
            System.out.println("\n MENÚ DE USUARIOS ");
            System.out.println("1. Insertar nuevo usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Buscar usuario por nombre");
            System.out.println("4. Eliminar usuario por ID");
            System.out.println("5. Editar usuario");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Ingrese edad: ");
                    Long edad = scanner.nextLong();

                    Usuario nuevoUsuario = new Usuario(nombre, edad);
                    usuarioRepository.insertarUsuario(nuevoUsuario);

                    System.out.println(" Usuario agregado correctamente.");
                    break;

                case 2:
                    System.out.println("\n Lista de usuarios:");
                    for (Usuario u : usuarioRepository.listarUsuarios()) {
                        System.out.println("Id: " + u.getId() +
                                ", Nombre: " + u.getNombre() +
                                ", Edad: " + u.getEdad());
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre del usuario a buscar: ");
                    String nombreBuscar = scanner.nextLine();
                    Usuario usuarioEncontrado = usuarioRepository.buscarUsuarioNombre(nombreBuscar);

                    if (usuarioEncontrado != null) {
                        System.out.println("Usuario encontrado:");
                        System.out.println("Id: " + usuarioEncontrado.getId() +
                                ", Nombre: " + usuarioEncontrado.getNombre() +
                                ", Edad: " + usuarioEncontrado.getEdad());
                    } else {
                        System.out.println("No se encontró ningún usuario con ese nombre.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el ID del usuario a eliminar: ");
                    int idEliminar = scanner.nextInt();

                    boolean eliminado = usuarioRepository.eliminarUsuarioId(idEliminar);
                    if (eliminado) {
                        System.out.println("Usuario con ID " + idEliminar + " eliminado correctamente.");
                    } else {
                        System.out.println("No se encontró un usuario con ese ID.");
                    }
                    break;

                case 5:
                    System.out.print("Ingrese el ID del usuario a editar: ");
                    int idEditar = scanner.nextInt();
                    scanner.nextLine(); // Limpiar buffer

                    System.out.print("Ingrese el nuevo nombre: ");
                    String nuevoNombre = scanner.nextLine();

                    System.out.print("Ingrese la nueva edad: ");
                    Long nuevaEdad = scanner.nextLong();

                    boolean editado = usuarioRepository.editarUsuario(idEditar, nuevoNombre, nuevaEdad);
                    if (editado) {
                        System.out.println("Usuario actualizado correctamente.");
                    } else {
                        System.out.println("No se pudo actualizar el usuario. Verifique el ID.");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
                    break;
            }

        } while (opcion != 6);

        scanner.close();
    }
}