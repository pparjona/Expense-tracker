package com.pablo_arjona.expense_tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ExpenseDTO {
    @NotBlank(message = "La descripción es obligatoria")
    private String description;

    @Positive(message = "El monto debe ser mayor a cero")
    private Double amount;
}

