package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TransportServiceImpl implements TransportService {

    @Autowired
    private TransportRepository transportRepository;

    @Override
    public String addTransport(Transport transport) {
        if (transport.getTransportId() == 0) {
            return "Transport ID must not be null or zero. Please provide a valid Transport ID.";
        }
        transportRepository.save(transport);
        return "Transport Added Successfully with ID: " + transport.getTransportId();
    }

    @Override
    public String deleteTransport(int transportId) {
        Optional<Transport> optional = transportRepository.findById(transportId);
        if (optional.isPresent()) {
            transportRepository.deleteById(transportId);
            return "Transport with ID " + transportId + " Deleted Successfully.";
        } else {
            return "Transport with ID " + transportId + " Not Found.";
        }
    }
}
