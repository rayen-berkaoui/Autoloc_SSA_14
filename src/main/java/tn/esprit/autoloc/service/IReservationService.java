package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation create(Reservation reservation);
    Reservation update(Long id, Reservation reservation);
    void delete(Long id);
    Reservation findById(Long id);
    List<Reservation> findAll();

    List<Reservation> findByDateDebutApres(LocalDate date);
    List<Reservation> findByDateFinAvant(LocalDate date);

    // Atelier JPQL
    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();

    // ===== DTO =====
    List<ReservationResponseDto> getAllReservationsDto();
    List<ReservationResponseDto> getReservationsDtoByClient(Long idClient);
}
