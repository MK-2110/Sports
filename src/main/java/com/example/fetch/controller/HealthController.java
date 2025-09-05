package com.example.fetch.controller;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {
	@GetMapping("/Health")
	private Map<String, String> Health() {
		return Map.of("status","OK","time", LocalDateTime.now().toString());
	}

}
