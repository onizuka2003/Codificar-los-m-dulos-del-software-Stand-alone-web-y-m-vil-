package com.quiet.empaques.repositorio;

import com.quiet.empaques.modelo.DisenoEmpaque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DisenoEmpaqueRepository extends JpaRepository<DisenoEmpaque, Long> {
}