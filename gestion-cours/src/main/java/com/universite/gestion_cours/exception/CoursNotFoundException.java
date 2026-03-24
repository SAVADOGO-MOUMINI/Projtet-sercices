package com.universite.gestion_cours.exception;

public class CoursNotFoundException extends RuntimeException {
    public CoursNotFoundException(Long id) {
        super("Cours non trouvé avec l'id : " + id);
    }
}
