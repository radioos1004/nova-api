package com.nova.api.services;

import com.nova.domain.entity.AgtMember;
import com.nova.domain.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public AgtMember getUserById(String id) {
        return userMapper.findByMember(id);
    }
}
