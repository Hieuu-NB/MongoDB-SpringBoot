package org.example.connectmongodb.repository;

import org.example.connectmongodb.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    // Bạn có thể viết query tùy chỉnh ở đây nếu cần
    User findByEmail(String email);
}