package springBoot.bank_Project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springBoot.bank_Project.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
	public User findByUsername(String username);
}
