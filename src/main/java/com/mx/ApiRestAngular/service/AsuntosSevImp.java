package com.mx.ApiRestAngular.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestAngular.dao.AsuntosDao;
import com.mx.ApiRestAngular.model.Asuntos;

@Service
public class AsuntosSevImp implements AsuntosServ {
	
	@Autowired
	AsuntosDao asuntosdao;
	
	@Transactional(readOnly = true)
	@Override
	public List<Asuntos> mostrarRegistros() {
		// TODO Auto-generated method stub
		List<Asuntos> registrosTabla = asuntosdao.findAll();
		
		return registrosTabla;
	}
	
	

}
