package com.bmk.nexus.dto.request;

import com.bmk.nexus.entity.ApplicationStatus;
import com.bmk.nexus.validation.NotBlankIfPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class UpdateJobApplicationRequestDto {

    @NotBlankIfPresent
    private String companyName;

    @NotBlankIfPresent
    private String jobTitle;

    @NotBlankIfPresent
    private String location;

    private ApplicationStatus status;

    @NotBlankIfPresent
    private String notes;

    @NotBlankIfPresent
    private String applicationUrl;

    private LocalDate appliedDate;
}
