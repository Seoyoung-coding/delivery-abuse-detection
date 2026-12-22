package com.example.admin.controller;

import com.example.admin.service.StatsAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/stats")
public class StatsAdminController {

    private final StatsAdminService statsAdminService;

    @GetMapping("/sellers/count")
    public long getTotalSellerCount() {
        return statsAdminService.getTotalSellerCount();
    }

}