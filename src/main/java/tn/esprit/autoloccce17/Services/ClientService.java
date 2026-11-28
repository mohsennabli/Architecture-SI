package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.ClientDTO;
import tn.esprit.autoloccce17.Entities.Client;
import tn.esprit.autoloccce17.Mappers.ClientMapper;

import java.util.List;
@Service
@AllArgsConstructor
public class ClientService implements IClientService {
    private ClientMapper clientMapper;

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
}
