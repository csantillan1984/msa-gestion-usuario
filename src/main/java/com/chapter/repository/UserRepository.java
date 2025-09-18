package com.chapter.repository;

import com.chapter.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    List<User> findAllByOrderByIdUsuarioAsc();
    
    boolean existsByLogin(String login);
    
    boolean existsByNumeroDocumento(String numeroDocumento);
    
    Optional<User> findByLogin(String login);
}
