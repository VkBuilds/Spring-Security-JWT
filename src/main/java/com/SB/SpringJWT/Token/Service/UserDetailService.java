package com.SB.SpringJWT.Token.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.SB.SpringJWT.Token.Entity.Users;
import com.SB.SpringJWT.Token.Repo.UserRepo;

@Service
public class UserDetailService implements UserDetailsService{
	
	@Autowired
	private UserRepo repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		Users user = repo.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User Not Found"));
		return new UserPrincipal(user);
	}

}
