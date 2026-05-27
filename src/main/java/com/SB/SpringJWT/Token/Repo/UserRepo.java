package com.SB.SpringJWT.Token.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SB.SpringJWT.Token.Entity.Users;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer>{
	
	Optional<Users> findByUsername(String username);

}
