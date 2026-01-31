package com.example.identity_service.mapper;

import com.example.identity_service.Entity.User;
import com.example.identity_service.dto.request.UserCreationRequest;
import com.example.identity_service.dto.request.UserUpdateRequest;
import com.example.identity_service.dto.respone.UserRespone;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-01-31T21:30:28+0700",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260129-1008, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toUser(UserCreationRequest request) {
        if ( request == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.username( request.getUsername() );
        user.password( request.getPassword() );
        user.fistName( request.getFistName() );
        user.lastName( request.getLastName() );
        user.dob( request.getDob() );

        return user.build();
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

        userRespone.username( user.getUsername() );
        userRespone.fistName( user.getFistName() );
        userRespone.lastName( user.getLastName() );
        userRespone.dob( user.getDob() );
        Set<String> set = user.getRoles();
        if ( set != null ) {
            userRespone.roles( new LinkedHashSet<String>( set ) );
        }

        return userRespone.build();
    }
}
