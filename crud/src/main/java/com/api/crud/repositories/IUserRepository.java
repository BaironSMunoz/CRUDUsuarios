package com.api.crud.repositories;

import com.api.crud.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

    /*Repositorio de acceso a datos para la entidad UserModel.
    Extiende JpaRepository para proporcionar operaciones CRUD y consultas sobre la tabla de usuarios.
    La anotación @Repository indica que esta interfaz es un componente de persistencia en Spring.
    */
@Repository
public interface IUserRepository extends JpaRepository<UserModel, Long> {
    // No se definen métodos adicionales; se utilizan los métodos estándar de JpaRepository.
}
