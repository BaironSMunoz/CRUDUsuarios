/*Integrante: Bairon Scott Muñoz Sepúlveda
 * Sección 1 Ingenieria de Software
 * Profesor: Gastón Marquéz - Roberto Anabalon*/

package com.api.crud;

import com.api.crud.models.UserModel;
import com.api.crud.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

//Indica que esta clase es un componente de Spring, lo que permite que
//sea instanciada como un bean
@Component
//CommandLineRunner es una interfaz de Spring boot, permite que Spring
//Ejecute el metodo run de la clase crudApplication
public class ConsoleApp implements CommandLineRunner {

    //Crea una instancia para usar los metodos de userService
    @Autowired
    private UserService userService;

    //Declaración del scanner para leer por teclado
    private final Scanner sc = new Scanner(System.in);
    @Autowired
    private DataSourceTransactionManagerAutoConfiguration dataSourceTransactionManagerAutoConfiguration;

    //Este metodo se ejecuta por CommandLineRunner al inicar el programa
    //lo que permite que el menu de la consola funcione en paralelo, al Spring
    //evitando que se congele esperando al usuario.
    @Override
    public void run(String... args) {
        new Thread(this::menuLoop, "ConsoleApp-Thread").start();
    }

    //Menu interactivo que se muestra en la terminal y permite escoger opciones
    private void menuLoop() {
        while (true) {
            Menu();
            String opcion = sc.nextLine().trim();
            try {
                switch (opcion) {
                    case "1":
                        crearUsuario();
                        break;
                    case "2":
                        listarUsuarios();
                        break;
                    case "3":
                        verUsuarioPorId();
                        break;
                    case "4":
                        actualizarUsuario();
                        break;
                    case "5":
                        borrarUsuario();
                        break;
                    case "6":
                        System.out.println("Programa finalizado, Adios.");
                        //termina la ejecución del programa
                        System.exit(0);
                        break;
                    default:
                        System.out.println("----------------");
                        System.out.println("Opción invalida.");
                        System.out.println("----------------");
                }

            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
                ex.printStackTrace(System.out);
            }
        }
    }
    //Menú visual que se llama en el menu anterior
    private void Menu() {
        System.out.println("\n========= MENÚ CRUD ========\n");
        System.out.println("1) Crear usuario");
        System.out.println("2) Listar todos los usuarios");
        System.out.println("3) Ver usuario por id");
        System.out.println("4) Actualizar usuario (solo número, correo, dirección)");
        System.out.println("5) Borrar usuario por id");
        System.out.println("6) Salir");
        System.out.println("----------------------------------------");
        System.out.print("opción: ");
    }
    //Metodo que permite ingresar usuarios por teclado y que son guardados en la BDD
    private void crearUsuario() {
        System.out.println("\n--- Creando un nuevo Usuario ---");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Apellido: ");
        String apellido = sc.nextLine().trim();
        String numero = "";
        boolean aux = true;
        do{
            System.out.println("Formato de número: 9XXXXXXXX (8 dígitos, comenzando con 9)");
            System.out.print("Número: ");
            String entrada = sc.nextLine();
            try {
                int num = Integer.parseInt(entrada);
                if(entrada.length() == 9 && entrada.charAt(0) == '9'){
                    numero = String.valueOf(num).trim();
                    aux = false;
                }else {
                    System.out.println("------------------------------------------------------------------------------");
                    System.out.println("El número debe contener los 9 números del formato de Chile, Ejemplo, 912345678");
                    System.out.println("------------------------------------------------------------------------------");
                }
            } catch (Exception e) {
                System.out.println("----------------------------------------------------------------------------------------");
                System.out.println("Formato de numero invalido");
                System.out.println("Ingrese solamente los 9 números correspondientes al formato de Chile, Ejemplo: 912345678");
                System.out.println("----------------------------------------------------------------------------------------");
            }
        }while (aux);
        System.out.print("Correo: ");
        String correo = sc.nextLine().trim();
        System.out.print("Dirección: ");
        String direccion = sc.nextLine().trim();

        //Se crea un objeto de tipo UserModel en el cual se guardan los datos ingresados anteriormente
        UserModel usuario = new UserModel();
        //Se agregan los valores al objeto creado, si algun valor fuera vacio, es decir que no se ingreso nada, el campo se guarda como null
        //Si viene con valor se guarda con el valor que se ingreso por teclado
        usuario.setNombre(nombre.isEmpty() ? null : nombre);
        usuario.setApellido(apellido.isEmpty() ? null : apellido);
        usuario.setNumero(numero.isEmpty() ? null : numero);
        usuario.setCorreo(correo.isEmpty() ? null : correo);
        usuario.setDireccion(direccion.isEmpty() ? null : direccion);

        //objeto auxiliar que permite llamar al metodo userService.guardarUsuario, para que se pueda crear un usuario
        UserModel usuarioAux = userService.guardarUsuario(usuario);
        System.out.println("------------------------");
        System.out.println("Usuario creado con exito");
    }

    private void listarUsuarios() {
        List<UserModel> listaUsuarios = userService.listarUsuarios();
        if (listaUsuarios.isEmpty()) {
            System.out.println("------------------------------------------------------");
            System.out.println("No se ha encontrado ningun usuario en la base de datos");
            System.out.println("------------------------------------------------------");
            return;
        }
        System.out.println("\n--- Lista de Usuarios ---");
        imprimirHeaderUsuarios();
        for (UserModel usuario : listaUsuarios) {
            imprimirUsuario(usuario);
        }
    }

    private void verUsuarioPorId() {
        Long id = 0L;
        System.out.print("Ingrese el ID del usuario que desea ver: ");
        try{
            id = sc.nextLong();
            sc.nextLine();
        }catch (Exception e){
            System.out.println("---------------------");
            System.out.println("ID inválido.");
            System.out.println("---------------------");
            sc.nextLine();
        }
        Optional<UserModel> opt = userService.buscarPorId(id);
        if (opt.isPresent()) {
            System.out.println();
            System.out.println("Usuario encontrado:");
            imprimirHeaderUsuarios();
            imprimirUsuario(opt.get());
        } else {
            System.out.println("--------------------------------------");
            System.out.println("No se encontro al usuario con id " + id);
            System.out.println("--------------------------------------");
        }
    }

    private void actualizarUsuario() {
        Long id = 0L;
        System.out.println("\n--- Actualizar datos de Usuario ---\n");
        System.out.println("IMPORTANTE: Solo se podra modificar el número, el email y la dirección");
        System.out.print("Ingrese el ID del usuario: ");
        try{
            id = sc.nextLong();
            sc.nextLine();
        }catch (Exception e){
            System.out.println("--------------------------------------");
            System.out.println("ID inválido.");
            System.out.println("--------------------------------------");
            sc.nextLine();
            return;
        }
        //Optional evita trabajar directamente con null, ya que sirve para
        //verificar si hay un usuario o no, en el caso de buscar por id
        //verifica si el usuario que se indico esta, o no esta
        Optional<UserModel> opt = userService.buscarPorId(id);
        if (opt.isEmpty()) {
            System.out.println("---------------------------------------");
            System.out.println("El usuario con id " + id + " no existe.");
            System.out.println("---------------------------------------");
            return;
        }
        UserModel actual = opt.get();
        System.out.println();
        System.out.println("Datos actuales del usuario: ");
        imprimirHeaderUsuarios();
        imprimirUsuario(actual);
        String numero = "";
        boolean aux = true;
        do{
            System.out.println("Formato de número: 9XXXXXXXX (8 dígitos, comenzando con 9)");
            System.out.print("Actualizar número:");
            String entrada = sc.nextLine();
            try {
                //Validación para que el numero telefonico sea de formato chileno
                int num = Integer.parseInt(entrada);
                if(entrada.length() == 9 && entrada.charAt(0) == '9'){
                    numero = String.valueOf(num);
                    aux = false;
                }else {
                    System.out.println("-------------------------------------------------------------------------------------");
                    System.out.println("ERROR: El número debe contener los 9 números del formato de Chile, Ejemplo, 912345678");
                    System.out.println("-------------------------------------------------------------------------------------");
                }
            } catch (Exception e) {
                System.out.println("----------------------------------------------------------------------------------------");
                System.out.println("Formato de numero invalido");
                System.out.println("Ingrese solamente los 9 números correspondientes al formato de Chile, Ejemplo: 912345678");
                System.out.println("----------------------------------------------------------------------------------------");
            }
        }while (aux);
        System.out.print("Actualizar correo: ");
        String correo = sc.nextLine().trim();
        System.out.print("Actualizar direccion: ");
        String direccion = sc.nextLine().trim();

        UserModel newDatosUsuario = new UserModel();
        newDatosUsuario.setNumero(numero.isEmpty() ? null : numero);
        newDatosUsuario.setCorreo(correo.isEmpty() ? null : correo);
        newDatosUsuario.setDireccion(direccion.isEmpty() ? null : direccion);

        //Busca un usuario por su Id, si lo encuentra actualiza sus datos, si no
        //estara vacio ya que no hay nigun usuario con ese id
        Optional<UserModel> actualizar = userService.actualizarPorId(id, newDatosUsuario);
        if (actualizar.isPresent()) {
            System.out.println();
            System.out.println("Usuario actualizado:");
            imprimirHeaderUsuarios();
            imprimirUsuario(actualizar.get());
        } else {
            System.out.println("-----------------------------");
            System.out.println("ERROR: No se pudo actualizar.");
            System.out.println("-----------------------------");
        }
    }
    private void borrarUsuario() {
        Long id;
        System.out.println("\n--- Borrar Usuario ---");
        System.out.print("ID a borrar: ");
        try{
            id = sc.nextLong();
            sc.nextLine();
        }catch (Exception e){
            System.out.println("-----------------------");
            System.out.println("ID inválido.");
            System.out.println("-----------------------");
            sc.nextLine();
            return;
        }
        /*si el usuario se elimina con exito se guarda un true en
        eliminado, para enviar el mensaje de confirmación, en cambio
        si hay algun problema al eliminarlo, como que no lo encontro, o no
        se pudo eliminar tendra un valor false y indicara que no se pudo
        eliminar*/
        boolean eliminado = userService.eliminarPorId(id);
        if(eliminado){
            System.out.println("---------------------------------------");
            System.out.println("Se ha eliminado al usuario con id " + id);
            System.out.println("---------------------------------------");
        }else{
            System.out.println("-----------------------------------------------");
            System.out.println("No se a podido eliminar al usuario con id " + id);
            System.out.println("------------------------------------------------");
        }
    }

    /*Metodo auxiliar para listar a los usuarios con el formato indicado*/
    /* Imprime el encabezado de la tabla */
    private void imprimirHeaderUsuarios() {
        String format = "%-5s %-15s %-15s %-12s %-25s %-30s%n";
        System.out.println("--------------------------------------------------------------------------------------------");
        System.out.printf(format, "ID", "Nombre", "Apellido", "Número", "Correo", "Dirección");
        System.out.println("--------------------------------------------------------------------------------------------");
    }
    /* Imprime SOLO una fila de usuario */
    private void imprimirUsuario(UserModel u) {
        String format = "%-5d %-15s %-15s %-12s %-25s %-30s%n";
        System.out.printf(format,
                u.getId() == null ? 0L : u.getId().longValue(),
                u.getNombre() == null ? "" : u.getNombre(),
                u.getApellido() == null ? "" : u.getApellido(),
                u.getNumero() == null ? "" : u.getNumero(),
                u.getCorreo() == null ? "" : u.getCorreo(),
                u.getDireccion() == null ? "" : u.getDireccion());
    }

}
