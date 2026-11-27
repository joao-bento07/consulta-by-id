package com.joao.consultausuarios.service;

import com.joao.consultausuarios.exception.UserNotFoundException;
import com.joao.consultausuarios.model.User;
import com.joao.consultausuarios.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    @DisplayName("Deve lançar UserNotFoundException quando o ID não existe")
    void shouldThrowUserNotFoundExceptionWhenUserDoesNotExist() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> userService.getUserById(99L));

        assertEquals("Usuário não encontrado com o ID: 99", exception.getMessage());
        verify(userRepository).findById(99L);
    }

    @Test
    @DisplayName("Deve retornar o usuário quando o ID existe")
    void shouldReturnUserWhenIdExists() {
        User user = new User("Maria Silva", "maria@email.com");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.getUserById(1L);

        assertSame(user, result);
        verify(userRepository).findById(1L);
    }
}