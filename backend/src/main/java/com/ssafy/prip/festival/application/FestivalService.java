package com.ssafy.prip.festival.application;

import com.ssafy.prip.festival.dto.FestivalDetailResponse;
import com.ssafy.prip.festival.dto.FestivalInfoResponse;
import com.ssafy.prip.festival.infrastructure.FestivalRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FestivalService {

    private final FestivalRepository festivalRepository;

    public List<FestivalInfoResponse> getAllFestivalInfos() {
        return festivalRepository.findAll()
                .stream().map(FestivalInfoResponse::from)
                .toList();
    }

    public FestivalDetailResponse getFestivalDetail(String id) {
        return FestivalDetailResponse.from(festivalRepository.findById(id).orElseThrow());
    }

}
