package com.ssafy.prip.festival.api;

import com.ssafy.prip.festival.application.FestivalApiService;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/festival")
public class FestivalController {

    private final FestivalApiService festivalApiService;

    @GetMapping("/update")
    public void getFestivalInfos() throws IOException {
        festivalApiService.updateFestivalData();
    }

}
