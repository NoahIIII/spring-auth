package com.noah.demo.repository;

import com.noah.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);

    @Query("select u from User u " +
            "left join fetch u.roles r " +
            "left join fetch r.permissions " +
            "where u.email = :email")
    Optional<User> findByEmailWithRolesAndPermissions(@Param("email") String email);
}
