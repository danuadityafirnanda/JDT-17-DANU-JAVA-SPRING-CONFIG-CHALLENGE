package com.indivaragroup.jdt17.spring.dasar.config.challenge.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "store")
@Component
@Getter
@Setter
@Validated
public class StoreProperties {
    @NotBlank
    private String name;
    @NotBlank
    private String city;
    private String currency;
    @NotNull
    @Min(value = 1)
    private Integer maxDailyOrder;
    private Boolean active;
}
