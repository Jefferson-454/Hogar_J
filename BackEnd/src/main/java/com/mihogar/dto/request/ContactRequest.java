package com.mihogar.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ContactRequest {

    @NotNull(message = "El ID de la propiedad es obligatorio")
    private Long propertyId;

    @NotBlank(message = "El mensaje no puede estar vacío")
    private String mensaje;

    private String telefonoContacto;
}