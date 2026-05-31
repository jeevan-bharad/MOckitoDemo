package com.jj.mokitodemo.repository;

import com.jj.mokitodemo.beans.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users,Integer> {
}
