package com.chapter.mapper;

import com.chapter.dto.RoleDTO;
import com.chapter.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface RoleMapper {
    
    RoleMapper INSTANCE = Mappers.getMapper(RoleMapper.class);
    
    Role toEntity(RoleDTO dto);
    
    RoleDTO toDto(Role entity);
    
    void updateEntityFromDto(RoleDTO dto, @MappingTarget Role entity);
}
