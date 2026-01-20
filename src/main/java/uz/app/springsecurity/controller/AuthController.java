package uz.app.springsecurity.controller;



import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.app.springsecurity.entity.User;
import uz.app.springsecurity.jwtConfig.JwtProvider;
import uz.app.springsecurity.payload.UserAuthDTO;
import uz.app.springsecurity.repository.RoleRepository;
import uz.app.springsecurity.repository.UserRepository;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    final UserRepository userRepository;
    final PasswordEncoder passwordEncoder;
    final RoleRepository roleRepository;
    final JwtProvider jwtProvider;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository, JwtProvider jwtProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
        this.jwtProvider = jwtProvider;
    }

    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@RequestBody UserAuthDTO userDto){
        User user = User
                .builder()
                .username(userDto.getUsername())
                .password(passwordEncoder.encode(userDto.getPassword()))
                .role(roleRepository.findById(2l).orElseThrow())
                .build();
        userRepository.save(user);
        return ResponseEntity.ok("muvaffaqiyatli saqlandi");
    }
    @PostMapping("/sign-in")
    public ResponseEntity<?> signIn(@RequestBody UserAuthDTO userDto){
        User user = userRepository.findUserByUsername(userDto.getUsername()).orElseThrow();
        if (passwordEncoder.matches(userDto.getPassword(), user.getPassword())) {

            String token = jwtProvider.generateToken(user.getUsername(), Map.of());
            return ResponseEntity.ok().body(token);
        }
        return ResponseEntity.ok("something went wrong");
    }
}
