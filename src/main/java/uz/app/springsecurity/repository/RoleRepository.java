package uz.app.springsecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.springsecurity.entity.Role;

public interface RoleRepository extends JpaRepository<Role,Long> {
}
