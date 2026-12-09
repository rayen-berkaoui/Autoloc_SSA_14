package tn.esprit.autoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

/**
 * Données renvoyées lors de la consultation d'une réservation :
 * les informations essentielles du client et du véhicule sont "aplaties",
 * les objets Client et Vehicule ne sont pas exposés.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDto {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    // Client
    private String nomClient;
    private String prenomClient;

    // Véhicule
    private String marque;
    private String modele;
    private String immatriculation;
}
