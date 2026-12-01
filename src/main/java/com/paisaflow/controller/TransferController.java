package com.paisaflow.controller;

import com.paisaflow.dto.Requests.TransferRequest;
import com.paisaflow.dto.Responses.TransferResponse;
import com.paisaflow.service.TransferService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {
    private final TransferService service;
    public TransferController(TransferService service) { this.service=service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public TransferResponse transfer(@Valid @RequestBody TransferRequest request) { return service.transfer(request); }
}
