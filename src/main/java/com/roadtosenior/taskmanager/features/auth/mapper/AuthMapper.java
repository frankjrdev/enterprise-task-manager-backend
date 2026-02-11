package com.roadtosenior.taskmanager.features.auth.mapper;

import com.roadtosenior.taskmanager.features.auth.dto.RegisterRequest;
import com.roadtosenior.taskmanager.features.users.domain.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AuthMapper {

    // Password y Roles se setean manualmente en el servicio, asi que los ignoramos aqui o los dejamos pasar y sobreescribimos.
    // MapStruct mapea username -> username y email -> email automaticamente.
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true) // La password se encodea manualmente
    @Mapping(target = "roles", ignore = true) // Roles por defecto se ponen manualmente
    @Mapping(target = "enabled", constant = "true")
    User toEntity(RegisterRequest request);
}
