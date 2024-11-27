package com.ssafy.prip.plan.domain;

import com.ssafy.prip.plan.enums.Region;
import com.ssafy.prip.user.domain.User;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Table(name = "plan")
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "is_private")
    private Boolean isPrivate;

    @Enumerated(EnumType.STRING)
    private Region region;

    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "total_days")
    private Integer totalDays;

    @Column(name = "image_path")
    private String imagePath;

    @OneToMany(mappedBy = "plan", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlanDetail> planDetails;

    public void addPlanDetail(PlanDetail planDetail) {
        if (planDetails == null) {
            planDetails = new ArrayList<>();
        }
        planDetails.add(planDetail);
    }

    public void updatePlanDetails(String title, String description, Integer totalDays, List<PlanDetail> planDetails,
                                  String imagePath) {
        this.title = title;
        this.description = description;
        this.totalDays = totalDays;
        this.imagePath = imagePath;
        if (this.planDetails != null) {
            this.planDetails.clear();
        } else {
            planDetails = new ArrayList<>();
        }
        planDetails.forEach(planDetail -> this.planDetails.add(planDetail));
    }

}
