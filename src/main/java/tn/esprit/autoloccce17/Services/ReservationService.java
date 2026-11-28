package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.ReservationDetailDTO;
import tn.esprit.autoloccce17.DTO.ReservationDTO;
import tn.esprit.autoloccce17.Entities.Reservation;
import tn.esprit.autoloccce17.Mappers.ReservationMapper;
import tn.esprit.autoloccce17.Repositories.ReservationRepository;

import java.time.LocalDate;
import java.util.List;
@Service
@AllArgsConstructor
public class ReservationService implements IReservationService {
    private ReservationRepository reservationRepository;
    private ReservationMapper reservationMapper;

    @Override
    public ReservationDTO CreateReservation(Reservation reservation) {
        return null;
    }

    @Override
    public void DeleteReservation(Reservation reservation) {

    }

    @Override
    public ReservationDTO UpdateReservation(Reservation reservation) {
        return null;
    }

    @Override
    public List<ReservationDTO> findAllReservations() {
        return reservationMapper.toDTOs(List.of());
    }

    // Projection JPQL construisant directement les DTO à partir de la jointure
    @Override
    public List<ReservationDetailDTO> findReservationDetails() {
        return reservationRepository.findReservationDetails();
    }

    @Override
    public List<ReservationDTO> findByDateDebutAfter(LocalDate date) {
        return reservationMapper.toDTOs(reservationRepository.findByDateDebutAfter(date));
    }

    @Override
    public List<ReservationDTO> findByDateFinBefore(LocalDate date) {
        return reservationMapper.toDTOs(reservationRepository.findByDateFinBefore(date));
    }

    @Override
    public List<ReservationDTO> getReservationsByClient(Long idClient) {
        return reservationMapper.toDTOs(reservationRepository.getReservationsByClient(idClient));
    }
}
