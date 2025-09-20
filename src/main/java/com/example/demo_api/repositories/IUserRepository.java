package com.example.demo_api.repositories;

import com.example.demo_api.models.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IUserRepository extends JpaRepository<User,Long> {

    Page<User> findAllByFullNameContains(String fullName, Pageable pageable);

}
