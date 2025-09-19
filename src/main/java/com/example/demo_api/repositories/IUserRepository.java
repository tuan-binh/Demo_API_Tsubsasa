package com.example.demo_api.repositories;

import com.example.demo_api.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUserRepository extends JpaRepository<User,Long> {
}
