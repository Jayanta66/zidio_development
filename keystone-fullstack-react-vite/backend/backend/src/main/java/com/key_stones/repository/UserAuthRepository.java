package com.key_stones.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.key_stones.entity.UserAuth;

@Repository
public interface UserAuthRepository extends JpaRepository<UserAuth, Long> {
	
	
//	Optional<UserAuth>findByUserEmail(String useremail);

	Optional<UserAuth> findByRestToken(String token);

	Optional<UserAuth> findByUserEmail(String useremail);
	
	

}
