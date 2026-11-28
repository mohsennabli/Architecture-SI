package tn.esprit.autoloccce17.Services;

import tn.esprit.autoloccce17.DTO.ClientDTO;
import tn.esprit.autoloccce17.DTO.ClientReservationCountDTO;
import tn.esprit.autoloccce17.Entities.Client;

import java.util.List;

public interface IClientService {

    ClientDTO addClient(Client client);
    void deleteClient(Client client);
    List<ClientDTO> FindAllClients();
    ClientDTO UpdateClient(Client client);

    List<ClientReservationCountDTO> countReservationsByClient();

}
