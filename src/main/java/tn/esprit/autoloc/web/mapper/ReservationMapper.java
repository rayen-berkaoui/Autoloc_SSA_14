package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    // idReservation, dateDebut, dateFin et statut ont le même nom : mappés automatiquement.
    // Les autres champs sont lus à travers les relations Reservation -> Client / Vehicule.
    @Mapping(source = "client.nom", target = "nomClient")
    @Mapping(source = "client.prenom", target = "prenomClient")
    @Mapping(source = "vehicule.marque", target = "marque")
    @Mapping(source = "vehicule.modele", target = "modele")
    @Mapping(source = "vehicule.immatriculation", target = "immatriculation")
    ReservationResponseDto toResponseDto(Reservation reservation);

    List<ReservationResponseDto> toResponseDtoList(List<Reservation> reservations);
}
