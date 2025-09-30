package com.exam.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.RequestParam;

import com.exam.app.entity.HuCatMonedaEntity;
import com.exam.app.entity.HuCatMonedaId;

public interface CatMonedaRepository extends JpaRepository<HuCatMonedaEntity, HuCatMonedaId>{
	@Query(value = "select clave_moneda from hu_cat_moneda where clave_moneda like %:moneda%",nativeQuery = true)
	List<String> getobtenerMoneda(@RequestParam("moneda")String moneda);
}