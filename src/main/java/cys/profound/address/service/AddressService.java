package cys.profound.address.service;

import cys.profound.address.domain.Address;
import cys.profound.address.dto.AddressCreate;
import cys.profound.address.dto.AddressDefaultAndList;
import cys.profound.address.dto.AddressList;
import cys.profound.address.dto.AddressOne;
import cys.profound.address.repository.AddressRepository;
import cys.profound.domain.Product;
import cys.profound.user.domain.User;
import cys.profound.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    public void addressCreate(AddressCreate addressCreate, Long userId) {
        User user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자"));
        Address address = Address.builder()
                .name(addressCreate.getName())
                .phone(addressCreate.getPhone())
                .zipCode(addressCreate.getZipCode())
                .address(addressCreate.getAddress())
                .detailAddress(addressCreate.getDetailAddress())
                .isDefault(addressCreate.isDefault())
                .user(user)
                .build();
        addressRepository.save(address);
    }

    public AddressDefaultAndList addressList(Long userId) {
        List<Address> addressListDomain = addressRepository.findByUserId(userId);
        Address defaultAddressDomain = addressRepository
                .findByUserIdAndIsDefaultTrue(userId);

//                .orElseThrow(() -> new IllegalArgumentException("기본 배송지가 없습니다."));
        System.out.println(defaultAddressDomain);

        if(addressListDomain.equals(null) && defaultAddressDomain.equals(null)){
          return null;
        }else if(defaultAddressDomain == null){
            List<AddressList> addressList = new ArrayList<>();
            for (Address address : addressListDomain) {
                AddressList addressListDTO = AddressList.builder()
                        .id(address.getId())
                        .name(address.getName())
                        .phone(address.getPhone())
                        .zipCode(address.getZipCode())
                        .address(address.getAddress())
                        .detailAddress(address.getDetailAddress())
                        .isDefault(address.isDefault())
                        .build();
                addressList.add(addressListDTO);
            }

            AddressDefaultAndList addressDefaultAndList = AddressDefaultAndList.builder()
                    .defaultAddress(null)
                    .addressList(addressList)
                    .build();

            return addressDefaultAndList;
        }else{
            List<AddressList> addressList = new ArrayList<>();
            for (Address address : addressListDomain) {
                AddressList addressListDTO = AddressList.builder()
                        .id(address.getId())
                        .name(address.getName())
                        .phone(address.getPhone())
                        .zipCode(address.getZipCode())
                        .address(address.getAddress())
                        .detailAddress(address.getDetailAddress())
                        .isDefault(address.isDefault())
                        .build();
                addressList.add(addressListDTO);
            }

            AddressList defaultAddress = AddressList.builder()
                    .id(defaultAddressDomain.getId())
                    .name(defaultAddressDomain.getName())
                    .phone(defaultAddressDomain.getPhone())
                    .zipCode(defaultAddressDomain.getZipCode())
                    .address(defaultAddressDomain.getAddress())
                    .detailAddress(defaultAddressDomain.getDetailAddress())
                    .isDefault(defaultAddressDomain.isDefault())
                    .build();

            AddressDefaultAndList addressDefaultAndList = AddressDefaultAndList.builder()
                    .defaultAddress(defaultAddress)
                    .addressList(addressList)
                    .build();

            return addressDefaultAndList;
        }
    }

    public AddressOne addressone(Long userId){
        Address defaultAddressDomain = addressRepository
                .findByUserIdAndIsDefaultTrue(userId);
//                .orElseThrow(() -> new IllegalArgumentException("기본 배송지가 없습니다."));

        AddressOne defaultAddress = AddressOne.builder()
                .id(defaultAddressDomain.getId())
                .name(defaultAddressDomain.getName())
                .phone(defaultAddressDomain.getPhone())
                .zipCode(defaultAddressDomain.getZipCode())
                .address(defaultAddressDomain.getAddress())
                .detailAddress(defaultAddressDomain.getDetailAddress())
                .isDefault(defaultAddressDomain.isDefault())
                .build();

        return defaultAddress;
    }
}
