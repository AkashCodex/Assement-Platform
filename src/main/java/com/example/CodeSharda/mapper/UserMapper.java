package com.example.CodeSharda.mapper;

import com.example.CodeSharda.dto.request.UserRequestDto;
import com.example.CodeSharda.entity.UserEntity;
import com.example.CodeSharda.pojo.UserPojo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface UserMapper {


    UserPojo toUserPojo(UserRequestDto dto);


    UserRequestDto toUserRequestDto(UserPojo pojo);

    UserEntity toUserEntity(UserRequestDto dto);
}
