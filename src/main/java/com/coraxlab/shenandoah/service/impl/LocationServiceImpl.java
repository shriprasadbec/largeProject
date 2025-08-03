package com.coraxlab.shenandoah.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coraxlab.shenandoah.dto.LocationDTO;
import com.coraxlab.shenandoah.entity.Location;
import com.coraxlab.shenandoah.repository.LocationRepository;
import com.coraxlab.shenandoah.service.LocationService;

@Service
public class LocationServiceImpl implements LocationService {
	@Autowired
	private LocationRepository locationRepository;

	public Location saveLocation(LocationDTO dto) {
		Location location = new Location();
		location.setUserId(dto.getUserId());
		location.setLatitude(dto.getLatitude());
		location.setLongitude(dto.getLongitude());
		location.setTimestamp(dto.getTimestamp());

		return locationRepository.save(location);
	}

	public List<Location> getUserLocations(String userId) {
		return locationRepository.findByUserId(userId);
	}
}
