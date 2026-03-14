package com.skillsphere.skillexchange.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SkillsDTO {
    private Long skillId;
    private String skillName;
    private String description;
    private String categoryName;
    private Long providerId;
    private String providerName;
}
