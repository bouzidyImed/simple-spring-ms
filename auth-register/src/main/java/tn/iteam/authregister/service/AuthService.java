package tn.iteam.authregister.service;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tn.iteam.authregister.config.JwtUtil;
import tn.iteam.authregister.dto.LoginResponseDto;
import tn.iteam.authregister.dto.RequestDto;
import tn.iteam.authregister.dto.RegistrationResponseDto;
import tn.iteam.authregister.enums.AccountStatus;
import tn.iteam.authregister.model.Client;
import tn.iteam.authregister.model.Role;
import tn.iteam.authregister.model.Salarie;
import tn.iteam.authregister.model.User;
import tn.iteam.authregister.repos.ClientRepository;
import tn.iteam.authregister.repos.RoleRepository;
import tn.iteam.authregister.repos.SalarieRepository;
import tn.iteam.authregister.repos.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AuthService {
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final ClientRepository clientRepository;
    private final SalarieRepository salarieRepository;
    public AuthService(JwtUtil jwtUtil, UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder, ClientRepository clientRepository, SalarieRepository salarieRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.clientRepository = clientRepository;
        this.salarieRepository = salarieRepository;
    }

    // Registration without token
    public RegistrationResponseDto register(Client client) {
        if (userRepository.findByEmail(client.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        client.setPassword(passwordEncoder.encode(client.getPassword()));

        Role clientRole = roleRepository.findByName("CLIENT")
                .orElseGet(() -> roleRepository.save(new Role("CLIENT")));

        if (client.getRoles() == null) client.setRoles(new ArrayList<>());
        client.getRoles().add(clientRole);

        userRepository.save(client);

        List<String> roles = client.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toList());

        return new RegistrationResponseDto(roles, "Client registered successfully");
    }


    public ResponseEntity<LoginResponseDto> login(RequestDto dto) {
        String email = dto.getEmail();
        String password = dto.getPassword();

        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponseDto(null, null, "Invalid email or password"));
        }

        User user = userOpt.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponseDto(null, null, "Invalid email or password"));
        }

        // Check if Salarie account is approved
        if (user instanceof Salarie) {
            Salarie salarie = (Salarie) user;
            if (salarie.getStatus() != AccountStatus.APPROVED) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new LoginResponseDto(null, null, "Account not approved"));
            }
        }

        // Extract role names
        List<String> roles = user.getRoles().stream()
                .map(Role::getAuthority)
                .collect(Collectors.toList());

        // Generate JWT token
        String token = jwtUtil.generateToken((UserDetails) user);

        // Return proper DTO
        LoginResponseDto response = new LoginResponseDto(token, roles, "Login successful");
        return ResponseEntity.ok(response);
    }

    private UserDetails buildUserDetails(String email, String password, String role) {
        return new org.springframework.security.core.userdetails.User(
                email,
                password,
                List.of(new SimpleGrantedAuthority(role))
        );
    }
}
