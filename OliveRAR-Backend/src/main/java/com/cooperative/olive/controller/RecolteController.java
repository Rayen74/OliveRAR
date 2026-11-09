package com.cooperative.olive.controller;

import com.cooperative.olive.entity.Recolte;
import com.cooperative.olive.service.RecolteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/recoltes")
@RequiredArgsConstructor
public class RecolteController {

    private final RecolteService recolteService;

    @PostMapping
    @PreAuthorize("hasRole('RESPONSABLE_CHEF_RECOLTE')")
    public ResponseEntity<Recolte> saveRecolte(@RequestBody Recolte recolte) {
        return ResponseEntity.ok(recolteService.save(recolte));
    }

    @GetMapping("/collecte/{collecteId}")
    public ResponseEntity<Recolte> getByCollecteId(@PathVariable String collecteId) {
        return recolteService.findOptionalByCollecteId(collecteId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }

    @GetMapping("/tournee/{tourId}")
    public ResponseEntity<Recolte> getAggregatedByTourId(@PathVariable String tourId) {
        return ResponseEntity.ok(recolteService.getAggregatedRecolteByTour(tourId));
    }

    @GetMapping("/tour/{tourId}/report")
    public ResponseEntity<byte[]> getReport(@PathVariable String tourId) throws IOException {
        byte[] contents = recolteService.generateReportPdf(tourId);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        String filename = "rapport_recolte_" + tourId + ".pdf";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");
        
        return new ResponseEntity<>(contents, headers, HttpStatus.OK);
    }
}
