package com.vishal.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vishal.config.JwtProvider;
import com.vishal.exception.UserException;
import com.vishal.model.User;
import com.vishal.repository.UserRepository;


@Service
public class UserServiceImplementation implements UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtProvider jwtProvider;
	
	
	@Override
	public User findUserById(Long userId) throws UserException {
		
		Optional<User> user=userRepository.findById(userId);
		if(user.isPresent())
		{
			return user.get();
		}
		
		throw new UserException("user not fount withid - "+userId);
	}

	@Override
	public User findUserProfileByJwt(String jwt) throws UserException {
		
		String email=jwtProvider.getEmailFromToken(jwt);
		
		User user=userRepository.findByEmail(email);
		if(user==null)
		{
			throw new UserException("user not fount with this email - "+email);
		}
		
		
		return user;
	}

}
