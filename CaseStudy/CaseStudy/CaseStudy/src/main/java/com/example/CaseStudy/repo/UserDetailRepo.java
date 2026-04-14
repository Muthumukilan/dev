package com.example.CaseStudy.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.CaseStudy.model.UserDetail;

public interface UserDetailRepo extends JpaRepository<UserDetail, Integer> {
	 @Query(value = "SELECT * FROM User_Detail WHERE user_Name = :username AND password = :password", nativeQuery = true)
	    UserDetail findUser(@Param("username") String username, @Param("password") String password);

	    // Alternative: JPA Query Method (Recommended)
	    UserDetail findByUserNameAndPassword(String userName, String password);
}
