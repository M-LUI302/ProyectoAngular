package com.mx.ApiRestAngular.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestAngular.model.Asuntos;
import com.mx.ApiRestAngular.service.AsuntosSevImp;

@RestController
@RequestMapping(path = "api/v1")
@CrossOrigin

public class AsuntoWebService {
	
	@Autowired
	AsuntosSevImp angularSevImp;
	
	@GetMapping(path = "mostrar")
	public List<Asuntos> mostrar(){
		return angularSevImp.mostrarRegistros();
	}


}
