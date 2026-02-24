package autenticacao.usuario.mapper;

import autenticacao.usuario.domain.User;
import autenticacao.usuario.dto.request.UserRequestDTO;
import autenticacao.usuario.dto.response.UserResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    User toRequestUserDto(UserRequestDTO userRequestDTO);

    UserResponseDTO toUserResponseDTO(User user);
}
