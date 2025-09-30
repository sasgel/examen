package com.exam.app.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.exam.app.service.EmpleadosService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;


@RestController
@RequestMapping("/api/")
public class ConsultaMonedaApi {
	@Autowired
	EmpleadosService empleadosService;
	
	@Operation(summary = "Obtener todos las monedas", description = "Devuelve una lista completa de monedas registradas.")
	@ApiResponse(responseCode = "200", description = "Lista de monedas obtenida exitosamente")
	@GetMapping
	public ResponseEntity<List<String>> buscarMoneda(@RequestParam("moneda") String moneda){
		return ResponseEntity.ok(empleadosService.obteniendoTodasMonedas(moneda));
	}
}
