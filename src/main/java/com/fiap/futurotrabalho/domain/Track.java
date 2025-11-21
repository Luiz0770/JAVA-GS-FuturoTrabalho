package com.fiap.futurotrabalho.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "TB_TRACK")
public class Track {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "O título não pode estar em branco")
    @Size(min = 5, max = 100, message = "O título deve ter entre 3 e 100 caracteres")
    private String title;

    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
    private String description;

    @Positive(message = "Tempo de duracao deve ser um número positivo")
    @Min(value = 1, message = "A duração mínima é de 1 hora")
    @Max(value = 100, message = "A duração máxima é de 100 horas")
    @NotNull(message = "A duração é obrigatória")
    private Integer duration;
}
