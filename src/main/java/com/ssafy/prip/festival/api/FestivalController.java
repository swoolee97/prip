package com.ssafy.prip.festival.api;

import com.ssafy.prip.festival.application.FestivalApiService;
import com.ssafy.prip.festival.application.FestivalService;
import com.ssafy.prip.festival.dto.FestivalDetailResponse;
import com.ssafy.prip.festival.dto.FestivalInfoResponse;
import java.io.IOException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/festival")
public class FestivalController {

    private final FestivalApiService festivalApiService;
    private final FestivalService festivalService;

    @PutMapping
    public void getFestivalInfos() throws IOException {
        festivalApiService.updateFestivalData();
    }

    @GetMapping
    public ResponseEntity<List<FestivalInfoResponse>> abc() {
        List<FestivalInfoResponse> festivalInfos = festivalService.getAllFestivalInfos();
        return ResponseEntity.ok(festivalInfos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FestivalDetailResponse> dfe(@PathVariable String id) {
        return ResponseEntity.ok(festivalService.getFestivalDetail(id));
    }

}
