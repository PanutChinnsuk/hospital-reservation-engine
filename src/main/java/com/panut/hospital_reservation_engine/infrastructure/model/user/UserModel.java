package com.panut.hospital_reservation_engine.infrastructure.model.user;

import com.panut.hospital_reservation_engine.core.model.statuslist.user.UserStatusEnum;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;
import java.util.UUID;

public interface UserModel {
    UUID getUserId();
    UserStatusEnum getUserStatusEnum();
    List<SimpleGrantedAuthority> getSimpleGrantedAuthorities();

}
