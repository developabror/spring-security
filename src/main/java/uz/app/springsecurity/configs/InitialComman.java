package uz.app.springsecurity.configs;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import uz.app.springsecurity.entity.Role;
import uz.app.springsecurity.entity.User;
import uz.app.springsecurity.entity.enums.AuthoritiesEnum;
import uz.app.springsecurity.entity.enums.RoleEnum;
import uz.app.springsecurity.repository.RoleRepository;
import uz.app.springsecurity.repository.UserRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class InitialComman implements CommandLineRunner {
    final RoleRepository roleRepository;
    final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        Role admin = new Role();
        admin.setRole(RoleEnum.ADMIN);
        admin.setAuthorities(List.of(AuthoritiesEnum.READ_ADMIN_DATA,AuthoritiesEnum.READ_MODERATOR_DATA));

        Role user = new Role();
        user.setRole(RoleEnum.USER);
        user.setAuthorities(List.of(AuthoritiesEnum.READ_USER_DATA));

        Role moderator = new Role();
        moderator.setRole(RoleEnum.MODERATOR);
        moderator.setAuthorities(List.of(AuthoritiesEnum.READ_MODERATOR_DATA));
        roleRepository.save(admin);
        roleRepository.save(user);
        roleRepository.save(moderator);


        User adminUser = new User();
        adminUser.setUsername("admin");
        adminUser.setRole(admin);
        adminUser.setPassword(passwordEncoder.encode("admin"));

        User moderatorUser = new User();
        moderatorUser.setUsername("moderator");
        moderatorUser.setRole(moderator);
        moderatorUser.setPassword(passwordEncoder.encode("moderator"));

        userRepository.saveAll(List.of(adminUser,moderatorUser));
    }
}
