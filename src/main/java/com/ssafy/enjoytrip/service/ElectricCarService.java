package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ElectricCarService {

    private final AddressRepository addressRepository;

    
}
