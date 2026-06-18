package org.latacunga.service;

import org.latacunga.entity.Persona;
import org.latacunga.repository.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    public List<Persona> consultaPersonas() {
        try {
            return personaRepository.findAll();
        }catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
