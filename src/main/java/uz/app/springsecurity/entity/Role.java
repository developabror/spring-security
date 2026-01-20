package uz.app.springsecurity.entity;

import jakarta.persistence.*;
import lombok.Data;
import uz.app.springsecurity.entity.enums.AuthoritiesEnum;
import uz.app.springsecurity.entity.enums.RoleEnum;

import java.util.List;

@Entity
@Data
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private RoleEnum role;
    @Enumerated(EnumType.STRING)
    private List<AuthoritiesEnum> authorities;
}
