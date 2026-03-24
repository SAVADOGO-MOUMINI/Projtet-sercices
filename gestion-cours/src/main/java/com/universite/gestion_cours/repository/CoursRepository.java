package com.universite.gestion_cours.repository;

import com.universite.gestion_cours.model.Cours;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoursRepository extends JpaRepository<Cours, Long> {
}