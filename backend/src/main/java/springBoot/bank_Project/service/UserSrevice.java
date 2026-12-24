package springBoot.bank_Project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springBoot.bank_Project.model.User;
import springBoot.bank_Project.repository.UserRepository;

@Service
public class UserSrevice {

	@Autowired
	UserRepository repo;
	
	public User login(User user) {
		User a = repo.findByUsername(user.getUsername());
		if(a != null) {
			if(a.getPassword().equals(user.getPassword())) {
				return a;
			}else {
				return null;
			}
		}
		return null;
	}
}
