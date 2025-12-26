package com.api.crud.controllers;

import com.api.crud.models.UserModel;
import com.api.crud.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/*Marca la clase como un controlador REST, indica a Spring
* que los metodos devuelven datos (JSON)*/
@RestController

/*Establece la ruta base de este controlador*/
@RequestMapping("/user")
public class UserController {

    /*Prepara una instancia del servicio de usuario en la variable*/
    @Autowired
    private UserService userService;

    /*Metodo para obtener todos los usuarios*/
    @GetMapping

    /*Obtiene todos los usuarios registrados.
    Retorna una lista de usuarios en formato JSON y el código HTTP 200 (OK).*/
    public ResponseEntity<List<UserModel>> getAllUsers() {
        List<UserModel> users = userService.listarUsuarios();
        return ResponseEntity.ok(users);
    }
    /*Metodo para crear un usuario*/
    @PostMapping
    /*Crea un nuevo usuario a partir del JSON recibido en el cuerpo de la petición.
    Retorna el usuario creado y el código HTTP 201 (CREATED).
    */
    public ResponseEntity<UserModel> saveUser(@RequestBody UserModel user) {
        UserModel created = userService.guardarUsuario(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /*Busca y retorna un usuario por su ID. Si el usuario existe, retorna el usuario y HTTP 200 (OK).
     Si no existe, retorna HTTP 404 (NOT FOUND).*/

    @GetMapping("/{id}")
    public ResponseEntity<UserModel> getUserById(@PathVariable Long id) {
        Optional<UserModel> opt = userService.buscarPorId(id);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /*Actualiza los datos de un usuario por su ID usando los datos recibidos en el cuerpo de la petición.
     Si el usuario existe, retorna el usuario actualizado y HTTP 200 (OK).
     Si no existe, retorna HTTP 404 (NOT FOUND).
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserModel> updateUserById(@PathVariable Long id, @RequestBody UserModel request) {
        Optional<UserModel> updated = userService.actualizarPorId(id, request);
        return updated.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /*Elimina un usuario por su ID.
     Si la eliminación es exitosa, retorna HTTP 204 (NO CONTENT).
     Si el usuario no existe, retorna HTTP 404 (NOT FOUND).
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id) {
        boolean ok = this.userService.eliminarPorId(id);
        if(ok){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.notFound().build();
        }
    }
}
