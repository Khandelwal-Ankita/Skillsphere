package com.skillsphere.skillexchange.Entity;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class RequestSkillsId implements Serializable {

    @Column(name = "REQUEST_ID")
    private Long requestId;

    @Column(name = "SKILL_ID")
    private Long skillId;
}

