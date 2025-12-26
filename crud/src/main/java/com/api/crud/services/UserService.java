package com.api.crud.services;

import com.api.crud.models.UserModel;
import com.api.crud.repositories.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    /*Inyección del repositorio de usuarios para acceder a la base de datos*/
    @Autowired
    private IUserRepository userRepository;

    /*Obtiene la lista de todos los usuarios registrados en la base de datos.
      @return Lista de objetos UserModel*/
    public List<UserModel> listarUsuarios() {
        return userRepository.findAll();
    }

    /*Guarda un nuevo usuario en la base de datos y retorna al usuario guardado*/
    public UserModel guardarUsuario(UserModel user) {
        return userRepository.save(user);
    }

    /*Busca a un usuario por su Id, y Optiona retorna si encontro al usuario o si no existe*/
    public Optional<UserModel> buscarPorId(long id) {
        return userRepository.findById(id);
    }

    /*Busca el usuario por su ID, y si existe, actualiza solo los campos que no sean nulos en el objeto recibido.
     Luego guarda y retorna el usuario actualizado dentro de un Optional. Si no existe, retorna un Optional vacío.
     */
    public Optional<UserModel> actualizarPorId(Long id, UserModel request) {
        return userRepository.findById(id).map(existing -> {
            if (request.getNumero() != null) existing.setNumero(request.getNumero());
            if (request.getCorreo() != null) existing.setCorreo(request.getCorreo());
            if (request.getDireccion() != null) existing.setDireccion(request.getDireccion());
            return userRepository.save(existing);
        });
    }

    /*Elimina un usuario por su ID. Retorna true si el usuario fue eliminado, false si no existe*/
    public Boolean eliminarPorId(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
