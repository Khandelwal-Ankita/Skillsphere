package com.skillsphere.skillexchange.dto;



import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class RequestsDTO {
    private Long requestId;
    private String title;
    private String description;
    private List<String> skillNames;
}
