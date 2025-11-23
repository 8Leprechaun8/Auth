package org.game.service.impl;

import org.game.dto.JwtAuthenticationResponseDto;
import org.game.dto.SignInRequestDto;
import org.game.dto.SignUpRequestDto;
import org.game.entity.Role;
import org.game.entity.User;
import org.game.exception.UserFoundException;
import org.game.exception.UserNotFoundException;
import org.game.repository.UserRepository;
import org.game.service.AuthenticationService;
import org.game.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private static String SIGNUP_SAME_LOGIN = "При регистрации найден пользователь с похожим логином";
    private static String SIGNIN_SAME_LOGIN = "При входе в систему не найден пользователь с похожим логином";
    private static String SIGNIN_SAME_PASSWORD = "При входе в систему не найден пользователь с похожим паролем";
    private static String NOT_FOUND = "Не найден пользователь";

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepository repository;

    @Override
    public JwtAuthenticationResponseDto signUp(SignUpRequestDto request) throws UserFoundException {
        try {
            String username = request.getUsername();
            repository.findByUsername(username)
                    .orElseThrow(() -> new UserNotFoundException(NOT_FOUND));
            throw new UserFoundException(SIGNUP_SAME_LOGIN);
        } catch (UserNotFoundException exception) {
            User user = new User(
                    null,
                    request.getFirstName(),
                    request.getSecondName(),
                    request.getLastName(),
                    request.getUsername(),
                    request.getPassword(),
                    Role.ROLE_USER,
                    request.getEmail(),
                    false
            );
            repository.save(user);
            String jwt = jwtService.generateToken(user);
            return new JwtAuthenticationResponseDto(jwt);
        }
    }

    @Override
    public JwtAuthenticationResponseDto signIn(SignInRequestDto request) throws UserNotFoundException {
        User user = null;
        try {
            String username = request.getUsername();
            user = repository.findByUsername(username)
                    .orElseThrow(() -> new UserNotFoundException(NOT_FOUND));
        } catch (UserNotFoundException exception) {
            throw new UserNotFoundException(SIGNIN_SAME_LOGIN);
        }
        if (!user.getPassword().equals(request.getPassword())) {
            throw new UserNotFoundException(SIGNIN_SAME_PASSWORD);
        }
        String jwt = jwtService.generateToken(user);
        return new JwtAuthenticationResponseDto(jwt);
    }

    /**
     * Получение пользователя по имени пользователя
     * <p>
     * Нужен для Spring Security
     *
     * @return пользователь
     */
    @Override
    public UserDetailsService userDetailsService() {
        return username -> {
            try {
                return repository.findByUsername(username)
                        .orElseThrow(() -> new UserNotFoundException("Пользователь не найден"));
            } catch (UserNotFoundException exception) {
                throw new RuntimeException(exception.getMessage());
            }
        };
    }
}
