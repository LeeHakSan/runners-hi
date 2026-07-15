package com.san.runnershi.run;

import com.san.runnershi.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface RunRepository extends JpaRepository<Run, Long> {

    Page<Run> findAllByUserOrderByStartedAtDesc(User user, Pageable pageable);

    List<Run> findByUserAndStatedAtBetween(User uer, LocalDateTime from, LocalDateTime to);

    Optional<Run> findByIdAndUser(Long id, User user);

}
