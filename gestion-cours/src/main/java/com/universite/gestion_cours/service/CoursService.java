package com.universite.gestion_cours.service;


import com.universite.gestion_cours.exception.CoursNotFoundException;
import com.universite.gestion_cours.model.Cours;
import com.universite.gestion_cours.repository.CoursRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursService {

    @Autowired
    private CoursRepository repository;

    // Lister tous les cours (avec pagination)
    public Page<Cours> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    // Lire un cours par id
    public Cours findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CoursNotFoundException(id));
    }

    // Créer un cours
    public Cours save(Cours cours) {
        return repository.save(cours);
    }

    // Remplacer complètement (PUT)
    public Cours update(Long id, Cours newCours) {
        Cours cours = findById(id);
        cours.setTitre(newCours.getTitre());
        cours.setEnseignant(newCours.getEnseignant());
        cours.setVolumeHoraire(newCours.getVolumeHoraire());
        cours.setActif(newCours.isActif());
        return repository.save(cours);
    }

    // Modifier partiellement (PATCH)
    public Cours patch(Long id, Cours partiel) {
        Cours cours = findById(id);
        if (partiel.getTitre() != null) cours.setTitre(partiel.getTitre());
        if (partiel.getEnseignant() != null) cours.setEnseignant(partiel.getEnseignant());
        if (partiel.getVolumeHoraire() > 0) cours.setVolumeHoraire(partiel.getVolumeHoraire());
        cours.setActif(partiel.isActif());
        return repository.save(cours);
    }

    // Supprimer
    public void delete(Long id) {
        findById(id); // vérifie l'existence
        repository.deleteById(id);
    }
}