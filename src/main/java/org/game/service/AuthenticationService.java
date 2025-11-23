package org.game.service;

import org.game.dto.JwtAuthenticationResponseDto;
import org.game.dto.SignInRequestDto;
import org.game.dto.SignUpRequestDto;
import org.game.exception.UserFoundException;
import org.game.exception.UserNotFoundException;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthenticationService {

    /**
     * Регистрация в системе
     *
     * @param request Данные пользователя
     * @return Токен
     */
    JwtAuthenticationResponseDto signUp(SignUpRequestDto request) throws UserFoundException;

    /**
     * Вход в систему
     *
     * @param request Данные пользователя
     * @return Токен
     */
    JwtAuthenticationResponseDto signIn(SignInRequestDto request) throws UserNotFoundException;

    /**
     * Получение пользователя по имени пользователя
     * <p>
     * Нужен для Spring Security
     *
     * @return пользователь
     */
    UserDetailsService userDetailsService();
}
