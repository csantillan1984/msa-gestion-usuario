package com.chapter.mapper;

import com.chapter.dto.UserDTO;
import com.chapter.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {
    
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    
    User toEntity(UserDTO dto);
    
    UserDTO toDto(User entity);
    
    void updateEntityFromDto(UserDTO dto, @MappingTarget User entity);
}
