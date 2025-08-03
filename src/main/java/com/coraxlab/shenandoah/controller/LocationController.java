package com.coraxlab.shenandoah.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.coraxlab.shenandoah.dto.LocationDTO;
import com.coraxlab.shenandoah.entity.Location;
import com.coraxlab.shenandoah.service.LocationService;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @PostMapping
    public Location saveLocation(@RequestBody LocationDTO locationDTO) {
        return locationService.saveLocation(locationDTO);
    }

    @GetMapping("/{userId}")
    public List<Location> getLocations(@PathVariable String userId) {
        return locationService.getUserLocations(userId);
    }

}
