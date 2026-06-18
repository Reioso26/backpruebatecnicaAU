package org.latacunga.resource;

import org.latacunga.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/persona")
public class PersonaResource {
    @Autowired
    private PersonaService personaService;

    @PostMapping("/list")
    public ResponseEntity<?> consultaPersonas(){
        try{
            return new ResponseEntity<>(personaService.consultaPersonas(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
