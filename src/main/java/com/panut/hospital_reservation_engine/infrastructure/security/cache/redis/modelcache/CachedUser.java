package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.panut.hospital_reservation_engine.core.model.statuslist.user.UserStatusEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.user.UserModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;
import java.util.UUID;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CachedUser implements UserModel {
    private UUID userId;
    private UserStatusEnum userStatusEnum;
    private List<String> roles;


    @JsonIgnore
    @Override
    public List<SimpleGrantedAuthority> getSimpleGrantedAuthorities() {
        return roles.stream().map(a -> new SimpleGrantedAuthority("ROLE_" + a))
                .toList();
    }
}
