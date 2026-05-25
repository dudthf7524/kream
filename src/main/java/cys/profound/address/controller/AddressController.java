package cys.profound.address.controller;

import cys.profound.address.dto.AddressCreate;
import cys.profound.address.dto.AddressDefaultAndList;
import cys.profound.address.dto.AddressList;
import cys.profound.address.dto.AddressOne;
import cys.profound.address.service.AddressService;
import cys.profound.user.dto.UserInfoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/address")
public class AddressController {
    private final AddressService addressService;

    @PostMapping("/create")
    public void AddressCreate(
            @AuthenticationPrincipal User user,
            @RequestBody AddressCreate addressCreate
    ) {
        Long userId = Long.valueOf(user.getUsername());
        addressService.addressCreate(addressCreate, userId);
    }

    @GetMapping("/list")
    public ResponseEntity<?> AddressList(
            @AuthenticationPrincipal User user
    ) {
        Long userId = Long.valueOf(user.getUsername());
        AddressDefaultAndList addressDefaultAndList = addressService.addressList(userId);
        return ResponseEntity.ok(addressDefaultAndList);
    }

    @GetMapping("/user")
    public ResponseEntity<?> AddressDetail(
            @AuthenticationPrincipal User user
    ) {
        Long userId = Long.valueOf(user.getUsername());
        AddressOne addressOne = addressService.addressone(userId);
        return ResponseEntity.ok(addressOne);
    }
}
