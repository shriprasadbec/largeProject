package com.coraxlab.shenandoah.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coraxlab.shenandoah.dto.LocationDTO;
import com.coraxlab.shenandoah.entity.Location;
import com.coraxlab.shenandoah.repository.LocationRepository;

import java.util.List;

public interface LocationService {

	Location saveLocation(LocationDTO dto);
	List<Location> getUserLocations(String userId);
}
