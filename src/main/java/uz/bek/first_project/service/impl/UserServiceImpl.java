package uz.bek.first_project.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.bek.first_project.exception.DataNotFoundException;
import uz.bek.first_project.model.entity.User;
import uz.bek.first_project.repository.UserRepository;
import uz.bek.first_project.service.UserService;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    public User getUserByUsername(final String username) {
        log.info("Getting user by username {}", username);
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new DataNotFoundException("Username not found with the username: " + username));
    }

    @Override
    public User createUser(final User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public boolean login(final String username, final String password) {
        final var user = getUserByUsername(username);
        return passwordEncoder.matches(password, user.getPassword());
    }
}
