package security.example.spring.security.services;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import security.example.spring.security.DTO.UserDTO;
import security.example.spring.security.entity.User;
import security.example.spring.security.exceptions.ResourceNotFoundException;
import security.example.spring.security.repositories.UserRepository;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserServiceImpl implements UserService{

    UserRepository userRepository;
    ModelMapper modelMapper;

    @Override
    public UserDTO getUserByid(Long userId) {
      User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User with this id " + userId + " not found."));
      return modelMapper.map(user, UserDTO.class);
    }

    @Override
    public UserDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User with this email " + email + " not found."));
        return modelMapper.map(user, UserDTO.class);
    }

    @Override
    public UserDTO save(UserDTO newUser){
        User user = modelMapper.map(newUser, User.class);
        return modelMapper.map(userRepository.save(user), UserDTO.class);
    }
}
