package com.nova.domain.mapper;
import com.nova.domain.entity.AgtMember;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {

    AgtMember findByMember(String email);
}
