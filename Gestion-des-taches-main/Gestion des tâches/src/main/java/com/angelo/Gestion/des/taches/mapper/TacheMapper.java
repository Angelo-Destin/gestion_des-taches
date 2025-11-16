package com.angelo.Gestion.des.taches.mapper;


import com.angelo.Gestion.des.taches.dto.TacheDto;
import com.angelo.Gestion.des.taches.models.Tache;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TacheMapper {
    Tache toEntity(TacheDto dto);
    TacheDto toDTO(Tache tache);
}
