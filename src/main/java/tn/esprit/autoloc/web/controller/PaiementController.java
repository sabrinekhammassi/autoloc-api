package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IPaiementService;
import tn.esprit.autoloc.web.dto.PaiementResponse;
import tn.esprit.autoloc.web.mapper.PaiementMapper;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
@Tag(name = "Paiements", description = "AutoLoc paiements API")
public class PaiementController {
    private final IPaiementService service;
    private final PaiementMapper mapper;

    @GetMapping
    @Operation(summary = "List paiement resources")
    public List<PaiementResponse> findAll() {
        return service.findAll().stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get paiement by ID")
    public PaiementResponse findById(@PathVariable Long id) {
        return mapper.toResponse(service.findById(id));
    }
}
