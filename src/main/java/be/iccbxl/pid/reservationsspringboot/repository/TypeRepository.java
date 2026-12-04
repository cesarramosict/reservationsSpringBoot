package be.iccbxl.pid.reservationsspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import be.iccbxl.pid.reservationsspringboot.model.Type;

/**
 * Accès aux données de la table types.
 *
 * @author Julio Ramos do Carmo
 */
public interface TypeRepository extends JpaRepository<Type, Long> {

    // Cherche un type par son nom (ex. « comédien »)
    Type findByType(String type);
}