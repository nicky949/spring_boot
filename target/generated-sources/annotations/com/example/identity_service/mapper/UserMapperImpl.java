package com.example.identity_service.mapper;

import com.example.identity_service.Entity.User;
import com.example.identity_service.dto.request.UserCreationRequest;
import com.example.identity_service.dto.request.UserUpdateRequest;
import com.example.identity_service.dto.respone.UserRespone;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-01-31T20:22:27+0700",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260129-1008, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toUser(UserCreationRequest request) {
        if ( request == null ) {
            return null;
        }

        User user = new User();

        user.setUsername( request.getUsername() );
        user.setPassword( request.getPassword() );
        user.setFistName( request.getFistName() );
        user.setLastName( request.getLastName() );
        user.setDob( request.getDob() );

        return user;
    }

    @Override
    public User updateUser(User user, UserUpdateRequest request) {
        if ( request == null ) {
            return user;
        }

        user.setPassword( request.getPassword() );
        user.setFistName( request.getFistName() );
        user.setLastName( request.getLastName() );
        user.setDob( request.getDob() );

        return user;
    }

    @Override
    public UserRespone toUserRespone(User user) {
        if ( user == null ) {
            return null;
        }

        UserRespone.UserResponeBuilder userRespone = UserRespone.builder();

        userRespone.dob( user.getDob() );
        userRespone.fistName( user.getFistName() );
        userRespone.lastName( user.getLastName() );
        userRespone.password( user.getPassword() );
        userRespone.username( user.getUsername() );

        return userRespone.build();
    }
}
