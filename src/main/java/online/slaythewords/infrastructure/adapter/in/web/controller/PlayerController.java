package online.slaythewords.infrastructure.adapter.in.web.controller;

import lombok.RequiredArgsConstructor;
import online.slaythewords.application.port.in.query.PlayerDetailsView;
import online.slaythewords.application.service.GetPlayerService;
import online.slaythewords.infrastructure.adapter.in.web.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/players")
@RequiredArgsConstructor
public class PlayerController {

    private final GetPlayerService getPlayerService;

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<PlayerDetailsView>> getPlayer(@PathVariable UUID id) {
        return ApiResponse.success(getPlayerService.getPlayerById(id), "Ok");
    }
}
