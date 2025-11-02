//package com.project.jobportal.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import com.project.jobportal.entity.Users;
//
//public interface UsersRepository extends JpaRepository<Users, Integer>{
//
//}

package com.project.jobportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.jobportal.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Integer> {
    //Users findByEmail(String email);
    
    Optional<Users> findByEmail(String email);
    
    
}
