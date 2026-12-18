package com.hatim.microservices.messagingconsumer.repository;

import com.hatim.microservices.messagingconsumer.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

