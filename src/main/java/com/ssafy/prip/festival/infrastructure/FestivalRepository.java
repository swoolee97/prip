package com.ssafy.prip.festival.infrastructure;

import com.ssafy.prip.festival.domain.Festival;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FestivalRepository extends JpaRepository<Festival, Integer> {
}
