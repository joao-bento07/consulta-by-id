package com.joao.consultausuarios.repository;

import com.joao.consultausuarios.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
