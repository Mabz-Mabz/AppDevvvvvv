package com.pup.taguig.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pup.taguig.DTO.OptionDTO;
import com.pup.taguig.Service.LookupService;

@RestController
@RequestMapping("/api")
public class LookupController {

    @Autowired
    LookupService lookupService;

    @GetMapping("/statuses")
    public ResponseEntity<List<OptionDTO>> retrieveAllStatuses() {
        return ResponseEntity.ok(lookupService.retrieveAllStatuses());
    }

    @GetMapping("/categories")
    public ResponseEntity<List<OptionDTO>> retrieveAllCategories() {
        return ResponseEntity.ok(lookupService.retrieveAllCategories());
    }

    @GetMapping("/tags")
    public ResponseEntity<List<OptionDTO>> retrieveAllTags() {
        return ResponseEntity.ok(lookupService.retrieveAllTags());
    }

}
