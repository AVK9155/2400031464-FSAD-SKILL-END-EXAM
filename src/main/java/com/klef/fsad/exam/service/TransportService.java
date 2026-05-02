package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;

public interface TransportService {
    String addTransport(Transport transport);
    String deleteTransport(int transportId);
}
