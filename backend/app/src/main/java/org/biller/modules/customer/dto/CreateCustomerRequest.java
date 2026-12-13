
package org.biller.modules.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateCustomerRequest(

    @NotBlank(message = "Customer name is required")
    @Size(max = 100, message = "Customer name cannot exceed 100 characters")
    String name,

    @NotBlank(message = "Contact number is required")
    @Pattern(
        regexp = "^[0-9]{10}$",
        message = "Contact number must contain exactly 10 digits"
    )
    String contact_no,

    @NotBlank(message = "Address is required")
    @Size(max = 150, message = "Address cannot exceed 150 characters")
    String address_line1,

    @Size(max = 150, message = "Address cannot exceed 150 characters")
    String address_line2,

    @Size(max = 150, message = "Address cannot exceed 150 characters")
    String address_line3,

    @Pattern(
        regexp = "^$|^[0-9A-Z]{15}$",
        message = "Invalid GSTIN format"
    )
    String GSTIN
) {}
