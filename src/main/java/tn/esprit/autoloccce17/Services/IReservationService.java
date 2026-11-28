package tn.esprit.autoloccce17.Services;

import tn.esprit.autoloccce17.DTO.ReservationDetailDTO;
import tn.esprit.autoloccce17.DTO.ReservationDTO;
import tn.esprit.autoloccce17.Entities.Reservation;

import java.util.List;

public interface IReservationService {


    ReservationDTO CreateReservation(Reservation reservation);
    void DeleteReservation(Reservation reservation);
    ReservationDTO UpdateReservation(Reservation reservation);
    List<ReservationDTO> findAllReservations();
    List<ReservationDetailDTO> findReservationDetails();
}
