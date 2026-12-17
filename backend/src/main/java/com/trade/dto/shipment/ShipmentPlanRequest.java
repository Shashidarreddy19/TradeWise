package com.trade.dto.shipment;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ShipmentPlanRequest {

    @NotBlank(message = "HS Code is required")
    @Pattern(regexp = "^\\d{4}(\\.\\d{2})?(\\.\\d{2})?$", message = "HS Code must be 4-10 digits (e.g., 0910.30)")
    private String hsCode;

    @NotBlank(message = "Product name is required")
    @Size(min = 3, max = 200, message = "Product name must be between 3 and 200 characters")
    private String productName;

    @NotBlank(message = "Origin location is required")
    @Size(min = 5, max = 200, message = "Origin location must be between 5 and 200 characters")
    private String originLocation;

    @NotBlank(message = "Destination country is required")
    private String destinationCountry;

    private String destinationCity;
    private String pickupAddress;

    @NotBlank(message = "Incoterm is required")
    private String incoterm; // EXW, FCA, FOB, CFR, CIF, DAP, DDP, DPU

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    @jakarta.validation.constraints.Max(value = 1000000, message = "Quantity cannot exceed 1,000,000 units")
    private Integer quantity;

    @NotNull(message = "Weight per unit is required")
    @DecimalMin(value = "0.01", message = "Weight per unit must be at least 0.01 kg")
    private BigDecimal weightPerUnitKg;

    // Dimensions per unit in cm (optional or default)
    private BigDecimal lengthCm;
    private BigDecimal widthCm;
    private BigDecimal heightCm;

    private String containerPreference; // 20FT, 40FT, 40HC, LCL, FCL, REEFER, OPEN_TOP, FLAT_RACK, TANK
    private Boolean isDangerousGoods;
    private String temperatureRequirement;

    private LocalDate expectedDispatchDate;
    private LocalDate expectedDeliveryDate;

    private String preferredTransportMode; // ROAD, RAIL, AIR, SEA, MULTIMODAL
}
