package com.skillsphere.skillexchange.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "SKILLS")
public class Skills {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SKILL_ID")
    private Long skillId;

    // Foreign key → Users(user_id)
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)

    private Users user;

    // Foreign key → Categories(category_id)
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)

    private Categories category;

    @Column(name = "skill_name", nullable = false)
    private String skillName;

    @Column(name = "description")
    private String description;
}
