package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.ClientDTO;
import tn.esprit.autoloccce17.DTO.ClientReservationCountDTO;
import tn.esprit.autoloccce17.Entities.Client;
import tn.esprit.autoloccce17.Mappers.ClientMapper;
import tn.esprit.autoloccce17.Repositories.ClientRepository;

import java.util.ArrayList;
import java.util.List;
@Service
@AllArgsConstructor
public class ClientService implements IClientService {
    private ClientMapper clientMapper;
    private ClientRepository clientRepository;

    @Override
    public ClientDTO addClient(Client client) {
        return null;
    }

    @Override
    public void deleteClient(Client client) {

    }

    @Override
    public List<ClientDTO> FindAllClients() {
        return clientMapper.toDTOs(List.of());
    }

    @Override
    public ClientDTO UpdateClient(Client client) {
        return null;
    }

    @Override
    public List<ClientReservationCountDTO> countReservationsByClient() {
        // Conversion des Object[] renvoyés par la requête JPQL en DTO lisibles
        List<ClientReservationCountDTO> resultats = new ArrayList<>();
        for (Object[] ligne : clientRepository.countReservationsByClient()) {
            resultats.add(new ClientReservationCountDTO(
                    (Long) ligne[0],
                    (String) ligne[1],
                    (String) ligne[2],
                    ((Number) ligne[3]).longValue()));
        }
        return resultats;
    }
}
