package cys.profound.user.controller;

import cys.profound.user.dto.UserInfoDTO;
import cys.profound.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    @GetMapping("/check")
    public ResponseEntity<?> authCheck(@AuthenticationPrincipal User user){
        Long userId = Long.valueOf(user.getUsername());
        UserInfoDTO userInfoDTO = userService.userInfo(userId);
        return ResponseEntity.ok(userInfoDTO);
    }
}
