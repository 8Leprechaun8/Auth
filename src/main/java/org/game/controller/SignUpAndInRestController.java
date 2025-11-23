package org.game.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.game.dto.JwtAuthenticationResponseDto;
import org.game.dto.SignInRequestDto;
import org.game.dto.SignUpRequestDto;
import org.game.exception.UserFoundException;
import org.game.exception.UserNotFoundException;
import org.game.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "SignUpAndInRestController", description = "REST-Контроллер по регистрации и входу в систему")
@RestController
@RequestMapping("/rest/auth")
public class SignUpAndInRestController {

    @Autowired
    private AuthenticationService authenticationService;

    /**
     * Регистрация в системе
     *
     * @param request Данные пользователя
     * @return Токен
     */
    @Operation(summary = "Регистрация")
    @PostMapping("/sign-up")
    public ResponseEntity<JwtAuthenticationResponseDto> signUp(@Valid @RequestBody SignUpRequestDto request) {
        try {
            JwtAuthenticationResponseDto token = authenticationService.signUp(request);
            return new ResponseEntity<JwtAuthenticationResponseDto>(token, HttpStatus.OK);
        } catch (UserFoundException exception) {
            return new ResponseEntity<JwtAuthenticationResponseDto>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Вход в систему
     *
     * @param request Данные пользователя
     * @return Токен
     */
    @Operation(summary = "Вход")
    @PostMapping("/sign-in")
    public ResponseEntity<JwtAuthenticationResponseDto> signIn(@Valid @RequestBody SignInRequestDto request) {
        try {
            JwtAuthenticationResponseDto token = authenticationService.signIn(request);
            return new ResponseEntity<JwtAuthenticationResponseDto>(token, HttpStatus.OK);
        } catch (UserNotFoundException exception) {
            return new ResponseEntity<JwtAuthenticationResponseDto>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
