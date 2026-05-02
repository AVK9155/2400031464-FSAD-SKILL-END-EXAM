package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transport")
public class TransportController {

    @Autowired
    private TransportService transportService;

    // POST - Add Transport
    @PostMapping("/add")
    public ResponseEntity<String> addTransport(@RequestBody Transport transport) {
        String response = transportService.addTransport(transport);
        return ResponseEntity.ok(response);
    }

    // DELETE - Delete Transport by ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteTransport(@PathVariable int id) {
        String response = transportService.deleteTransport(id);
        return ResponseEntity.ok(response);
    }
}
