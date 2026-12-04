package com.escapees.my_room.domain.user.repository;

import com.escapees.my_room.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
