package cys.profound.user.service;

import cys.profound.user.domain.User;
import cys.profound.user.dto.UserInfoDTO;
import cys.profound.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User oauthLogin(String provider, String providerId, String email, String name) {
        // 1. provider + providerId로 기존 사용자 찾기
        Optional<User> existingUser = userRepository
                .findByProviderAndProviderId(provider, providerId);

        if (existingUser.isPresent()) {
            User user = existingUser.get();
            user.setUpdateAt(LocalDateTime.now());
            return userRepository.save(user);
        } else {
            User newUser = User.builder()
                    .provider(provider)
                    .providerId(providerId)
                    .userName(name)
                    .userEmail(email)
                    .createdAt(LocalDateTime.now())
                    .updateAt(LocalDateTime.now())
                    .build();
            return userRepository.save(newUser);
        }
    }

    public UserInfoDTO userInfo(Long userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            UserInfoDTO userInfoDTO = UserInfoDTO.builder()
                    .userName(user.getUserName())
                    .build();

            return userInfoDTO;
        }else{
            return null;
        }
    }
}
