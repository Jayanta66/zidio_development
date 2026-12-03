package com.key_stones.security;

//import java.security.Permissions;

//import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

//import com.key_stones.ENUM.Permissions;
//import com.key_stones.entity.UserAuth;
//import com.key_stones.repository.UserAuthRepository;


//@Service
//public abstract class CustomUserDetailsService implements UserDetailsService{
//
//	private UserAuthRepository userRepo;
//	
//	
//	
////	public CustomUserDetailsService(UserAuthRepository userRepo) {
////		super();
////		this.userRepo = userRepo;
////	}
//
//
//
//	public UserDetails loadByUserEmail(String userEmail) throws Exception{
//		UserAuth user =userRepo.findByUserEmail(userEmail).orElseThrow(
//				
//				()-> new RuntimeException("User not found")
//				);
//		Set<Permissions> perm = RoleBasedPermission.getRoleBasedPermission()
//				.get(user.getRole());
//	//	return new org.springframework.security.core.userdetails.User(user.getUserEmail(), user.getPassword(), null);
//		
//		return new User(user.getUserEmail(), user.getPassword(), null);
//	}
//	
//}

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.key_stones.ENUM.Permissions;
import com.key_stones.entity.UserAuth;
import com.key_stones.repository.UserAuthRepository;


@Service
public abstract class CustomUserDetailsService implements UserDetailsService {
	
	@Autowired
	private UserAuthRepository userRepo;
	
	 public UserDetails loadByUserEmail(String useremail) {
		
		UserAuth user = userRepo.findByUserEmail(useremail)
				             .orElseThrow(()-> new RuntimeException("User not found"));
		
		Set<Permissions>perm= RoleBasedPermission.getRoleBasedPermission()
				             .get(user.getRole());
		return new org.springframework.security.core.userdetails
			//	.User(user.getUseremail(),user.getPassword(),null);
		.User(user.getUserEmail(),user.getPassword(),null);

	}
}
