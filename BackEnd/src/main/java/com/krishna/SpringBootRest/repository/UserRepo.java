package com.krishna.SpringBootRest.repository;

import com.krishna.SpringBootRest.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Integer>
{
    public User findByUsername(String username);
}
