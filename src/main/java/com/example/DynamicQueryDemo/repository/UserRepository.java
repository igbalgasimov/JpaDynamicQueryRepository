package com.example.DynamicQueryDemo.repository;


import com.beyt.jdq.jpa.repository.JpaDynamicQueryRepository;
import com.example.DynamicQueryDemo.entity.User;
import org.springframework.stereotype.Repository;
@Repository
public interface UserRepository extends JpaDynamicQueryRepository<User, Long> {
}
