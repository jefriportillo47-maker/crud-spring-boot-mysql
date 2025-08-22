// src/main/java/com/example/cruddemo/repository/UsuarioRepository.java
package com.example.cruddemo.repository;

import com.example.cruddemo.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // JpaRepository ya incluye métodos básicos CRUD:
    // save(), findAll(), findById(), deleteById(), etc.

    // Aquí puedes agregar métodos personalizados si los necesitas
    // Por ejemplo:
    // Usuario findByEmail(String email);
}