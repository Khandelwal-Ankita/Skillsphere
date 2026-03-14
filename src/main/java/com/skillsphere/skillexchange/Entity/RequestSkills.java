package com.skillsphere.skillexchange.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "REQUEST_SKILLS")
public class RequestSkills {

    @EmbeddedId
    private RequestSkillsId id;

    @ManyToOne
    @MapsId("requestId")
    @JoinColumn(name = "REQUEST_ID")
    @JsonIgnore
    private Requests request;

    @ManyToOne
    @MapsId("skillId")
    @JoinColumn(name = "SKILL_ID")
    private Skills skill;
    public RequestSkills(Requests request, Skills skill) {
        this.id = new RequestSkillsId(request.getRequestId(), skill.getSkillId());
        this.request = request;
        this.skill = skill;
    }


}
