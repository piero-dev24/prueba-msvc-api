package com.msvc.producto.model; // ← esto falta al inicio del archivo
import java.math.BigDecimal;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Table(name = "product")
public class Product {
    
    @Id
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100)
    private String name;

    private String description;

    @NotNull(message = "El precio es obligatorio")
     private BigDecimal price;

    private Integer stock = 0;
    private Boolean active = true;
}
