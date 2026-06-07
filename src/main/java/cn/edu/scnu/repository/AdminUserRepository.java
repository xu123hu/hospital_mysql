package cn.edu.scnu.repository;

import cn.edu.scnu.entity.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminUserRepository extends JpaRepository<AdminUser, String> {
    AdminUser findByUsernameAndPassword(String username, String password);
}
