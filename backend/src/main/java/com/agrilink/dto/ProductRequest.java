package com.agrilink.dto;

import com.agrilink.entity.Product;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductRequest {

    @NotBlank(message = "Product name is required")
    private String name;

    @NotNull(message = "Category is required")
    private Product.Category category;

    private String description;

    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    @NotNull(message = "Price is required")
    private Double price;

    @NotBlank(message = "Unit of measure is required")
    private String unitOfMeasure;

    @Min(value = 0, message = "Quantity cannot be negative")
    @NotNull(message = "Quantity is required")
    private Integer availableQuantity;
}
