package com.san.runnershi.run;

import com.san.runnershi.course.Course;
import com.san.runnershi.user.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "run_tb")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Run {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @Lob
    @Column(columnDefinition = "JSON")
    private String pathData;

    @Column(nullable = false)
    private Double distance;   // 총 거리     | km

    @Column(nullable = false)
    private Integer duration;  // 시간 기록   | hh : mm : ss

    @Column(nullable = false)
    private Double avgPace;    // 평균 페이스 | 분 / km | ex) 5.7 = 5분42초/km

    @Column(nullable = false)
    private Double avgSpeed;   // 평균 속력   | km/h

    private Integer cadence;   // 분당 걸음 수 (spm), 센서 없으면 null 허용

    private String photoUrl;    // 러닝 종료 후 촬영한 사진 (스토리지 URL, 없으면 null)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RunSource runSource;

    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @Builder
    public Run(User user, Course course, String pathData, Double distance,
               Integer duration, Double avgPace, Double avgSpeed, Integer cadence,
               String photoUrl, RunSource runSource, LocalDateTime startedAt, LocalDateTime finishedAt) {
        this.user = user;
        this.course = course;
        this.pathData = pathData;
        this.distance = distance;
        this.duration = duration;
        this.avgPace = avgPace;
        this.avgSpeed = avgSpeed;
        this.cadence = cadence;
        this.photoUrl = photoUrl;
        this.runSource = runSource;
        this.startedAt = startedAt;
        this.finishedAt = finishedAt;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

}
