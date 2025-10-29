package com.ceiba.biblioteca.utils;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class Mapper {

    private final ModelMapper modelMapper = new ModelMapper();

    public <E, D> D toDTO(E entity, Class<D> dtoClass) {
        return modelMapper.map(entity, dtoClass);
    }

    public <E, D> E toEntity(D dto, Class<E> entityClass) {
        return modelMapper.map(dto, entityClass);
    }

    public <E, D> List<D> toDTOList(List<E> entities, Class<D> dtoClass) {
        return entities.stream()
                .map(e -> toDTO(e, dtoClass))
                .collect(Collectors.toList());
    }

    public <E, D> List<E> toEntityList(List<D> dtos, Class<E> entityClass) {
        return dtos.stream()
                .map(d -> toEntity(d, entityClass))
                .collect(Collectors.toList());
    }
}
