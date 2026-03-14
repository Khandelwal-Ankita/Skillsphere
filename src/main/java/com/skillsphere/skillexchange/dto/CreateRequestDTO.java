package com.skillsphere.skillexchange.dto;

import lombok.Data;
import java.util.List;

@Data
public class CreateRequestDTO {
    private Long requesterId;
    private String title;
    private String description;
    private List<Long> skillIds;
}
