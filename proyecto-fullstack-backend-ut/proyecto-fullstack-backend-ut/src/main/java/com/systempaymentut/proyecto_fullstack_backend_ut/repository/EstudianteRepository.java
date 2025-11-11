package com.systempaymentut.proyecto_fullstack_backend_ut.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.systempaymentut.proyecto_fullstack_backend_ut.entities.Estudiante;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante,String>{
    
    //Metodo personalizado para buscar un estudiente en especifico
    Estudiante findByCodigo(String codigo);

    //lista de los estudiantes pertenecienmtes a un programa en especifico
    List<Estudiante> findByProgramaId(String programaId);


}
