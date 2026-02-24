package autenticacao.usuario.controller;

import autenticacao.usuario.domain.User;
import autenticacao.usuario.dto.request.UserRequestDTO;
import autenticacao.usuario.dto.response.UserResponseDTO;
import autenticacao.usuario.mapper.UserMapper;
import autenticacao.usuario.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService service;

    private final UserMapper mapper;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody @Valid UserRequestDTO userRequestDTO) {
        User userToSave = mapper.toRequestUserDto(userRequestDTO);

        User register = service.register(userToSave);

        UserResponseDTO responseDTO = mapper.toUserResponseDTO(register);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> login(@RequestBody @Valid UserRequestDTO userRequestDTO) {
        User login = service.login(userRequestDTO.getEmail(), userRequestDTO.getPassword());

        UserResponseDTO responseDTO = mapper.toUserResponseDTO(login);
        return ResponseEntity.ok(responseDTO);
    }
}
