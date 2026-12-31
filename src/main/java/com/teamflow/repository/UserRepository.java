package com.teamflow.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.teamflow.entity.User;



public interface UserRepository extends JpaRepository<User,Long> {
	
	Optional<User> findByEmail(String email);
	
	List<User> findByFirstName(String firstName);
	
	List<User> findByLastName(String lastName);
	
	Optional<User> existsByEmail(String email);
	
	long countByRole(Enum role);

}
