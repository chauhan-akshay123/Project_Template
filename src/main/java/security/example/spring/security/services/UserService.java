package security.example.spring.security.services;

import security.example.spring.security.DTO.UserDTO;
import security.example.spring.security.entity.User;

public interface UserService {

    UserDTO getUserByid(Long userId);

    UserDTO getUserByEmail(String email);

    UserDTO save(UserDTO newUser);
}
